package com.tencent.mm.mm7zip;

import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Writer;

/* loaded from: classes8.dex */
public class SevenZipException extends IOException {
    private static final String NEW_LINE = System.getProperty("line.separator");
    private static final long serialVersionUID = 42;
    private Throwable causeFirstPotentialThrown;
    private Throwable causeLastPotentialThrown;
    private Throwable causeLastThrown;

    public static class PrintStreamWriter extends Writer {
        private final PrintStream printStream;

        public PrintStreamWriter(PrintStream printStream) {
            this.printStream = printStream;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.printStream.close();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            this.printStream.flush();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i16, int i17) {
            if (i16 == 0 && i17 == cArr.length) {
                this.printStream.print(cArr);
            } else {
                this.printStream.print(new String(cArr, i16, i17));
            }
        }
    }

    public static class StackTraceWriter extends Writer {
        private int indexInMessage;
        private final String message;
        private boolean newlineFound;
        private PrintWriter writer;

        public StackTraceWriter(PrintWriter printWriter, String str) {
            super(printWriter);
            this.newlineFound = true;
            this.writer = printWriter;
            this.message = str;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.writer.close();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            this.writer.flush();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i16, int i17) {
            for (int i18 = 0; i18 < i17; i18++) {
                char c16 = cArr[i18];
                if (c16 == '\n' || c16 == '\r') {
                    this.newlineFound = true;
                } else {
                    if (this.newlineFound) {
                        if (this.message.charAt(this.indexInMessage) == ' ') {
                            this.writer.write("| ");
                        } else {
                            this.writer.write(this.message.charAt(this.indexInMessage));
                            this.writer.write(32);
                        }
                        int i19 = this.indexInMessage + 1;
                        this.indexInMessage = i19;
                        if (i19 >= this.message.length()) {
                            this.indexInMessage = 0;
                        }
                    }
                    this.newlineFound = false;
                }
                this.writer.write(cArr[i18]);
            }
        }
    }

    public SevenZipException() {
    }

    private static String getMessageForPrintStackTraceExtended(Throwable th6) {
        return th6 instanceof SevenZipException ? ((SevenZipException) th6).getMessage(true) : th6.toString();
    }

    private void printMessageToStringBuilder(String str, StringBuilder sb6, Throwable th6) {
        sb6.append(th6.getClass().getCanonicalName());
        sb6.append(": ");
        if (!(th6 instanceof SevenZipException)) {
            sb6.append(th6.getMessage());
            return;
        }
        ((SevenZipException) th6).printToStringBuilder(str + "  ", sb6, false);
    }

    private static void printStackTraceOfThrowable(PrintWriter printWriter, Throwable th6, Throwable th7) {
        if (th6 instanceof SevenZipException) {
            printStackTraceToPrintWriter(printWriter, (SevenZipException) th6, th7);
        } else {
            printStackTraceRecursive(printWriter, th6, th7);
        }
    }

    private static void printStackTraceRecursive(PrintWriter printWriter, Throwable th6, Throwable th7) {
        int i16;
        StackTraceElement[] stackTrace = th6.getStackTrace();
        if (th7 != null) {
            StackTraceElement[] stackTrace2 = th7.getStackTrace();
            int length = stackTrace2.length - 1;
            int length2 = stackTrace.length - 1;
            i16 = 0;
            while (length >= 3 && length2 >= 3 && stackTrace2[length].equals(stackTrace[length2])) {
                length--;
                length2--;
                i16++;
            }
        } else {
            i16 = 0;
        }
        if (i16 <= 3) {
            i16 = 0;
        }
        if (th7 == null) {
            printWriter.println(getMessageForPrintStackTraceExtended(th6));
        } else {
            printWriter.println("Caused by: " + getMessageForPrintStackTraceExtended(th6));
        }
        for (int i17 = 0; i17 < stackTrace.length - i16; i17++) {
            printWriter.println("\tat " + stackTrace[i17]);
        }
        if (i16 > 0) {
            printWriter.println("\t... " + i16 + " more");
        }
        if (th6.getCause() != null) {
            printStackTraceOfThrowable(printWriter, th6.getCause(), th6);
        }
    }

    private static void printStackTraceToPrintWriter(PrintWriter printWriter, SevenZipException sevenZipException, Throwable th6) {
        if (sevenZipException.causeLastThrown == null && sevenZipException.causeFirstPotentialThrown == null && sevenZipException.causeLastPotentialThrown == null) {
            printStackTraceRecursive(printWriter, sevenZipException, th6);
        }
        printWriter.println("+------ SevenZipException with multiple 'cause by' exceptions. Stacktraces for all involved exceptions:");
        printWriter.println("+-- The SevenZipException itself with first thrown 'cause by' exception (first cause): ");
        printStackTraceRecursive(new PrintWriter(new StackTraceWriter(printWriter, "  FIRST THROWN CAUSE ")), sevenZipException, th6);
        if (sevenZipException.causeLastThrown != null) {
            printWriter.println("+-- Last thrown 'cause by' exception (last cause): ");
            printStackTraceOfThrowable(new PrintWriter(new StackTraceWriter(printWriter, "  LAST THROWN CAUSE ")), sevenZipException.causeLastThrown, sevenZipException);
        }
        if (sevenZipException.causeFirstPotentialThrown != null) {
            printWriter.println("+-- First thrown potential 'cause by' exception, thrown in an other thread (first possible cause): ");
            printStackTraceOfThrowable(new PrintWriter(new StackTraceWriter(printWriter, "  FIRST THROWN POTENTIAL CAUSE ")), sevenZipException.causeFirstPotentialThrown, sevenZipException);
        }
        if (sevenZipException.causeLastPotentialThrown != null) {
            printWriter.println("+-- Last thrown potential 'cause by' exception, thrown in an other thread (last possible cause): ");
            printStackTraceOfThrowable(new PrintWriter(new StackTraceWriter(printWriter, "  LAST THROWN POTENTIAL CAUSE ")), sevenZipException.causeLastPotentialThrown, sevenZipException);
        }
        printWriter.println("+------ End of stacktrace of SevenZipException with multiple 'cause by' exceptions");
    }

    private void printToStringBuilder(String str, StringBuilder sb6, boolean z16) {
        String message = super.getMessage();
        if (message == null) {
            sb6.append("No message");
        } else {
            sb6.append(message);
        }
        if (str.length() == 0 && !z16) {
            sb6.append(NEW_LINE);
            sb6.append("This SevenZipException has multiple 'cause by' exceptions. Use one of the SevenZipException.printStackTraceExtended(..) methods to get stack trace of last thrown and first/last potiential thrown 'cause by' exceptions.");
        }
        Throwable cause = getCause();
        if (cause != null) {
            sb6.append(NEW_LINE);
            sb6.append(str);
            sb6.append("Caused by (first thrown): ");
            printMessageToStringBuilder(str, sb6, cause);
        }
        if (this.causeLastThrown != null) {
            sb6.append(NEW_LINE);
            sb6.append(str);
            sb6.append("Caused by (last thrown): ");
            printMessageToStringBuilder(str, sb6, this.causeLastThrown);
        }
        if (this.causeFirstPotentialThrown != null) {
            sb6.append(NEW_LINE);
            sb6.append(str);
            sb6.append("Caused by (first potential thrown): ");
            printMessageToStringBuilder(str, sb6, this.causeFirstPotentialThrown);
        }
        if (this.causeLastPotentialThrown != null) {
            sb6.append(NEW_LINE);
            sb6.append(str);
            sb6.append("Caused by (last potential thrown): ");
            printMessageToStringBuilder(str, sb6, this.causeLastPotentialThrown);
        }
    }

    private void setCauseFirstPotentialThrown(Throwable th6) {
        this.causeFirstPotentialThrown = th6;
    }

    private void setCauseLastPotentialThrown(Throwable th6) {
        this.causeLastPotentialThrown = th6;
    }

    private void setCauseLastThrown(Throwable th6) {
        this.causeLastThrown = th6;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return super.getCause();
    }

    public Throwable getCauseFirstPotentialThrown() {
        return this.causeFirstPotentialThrown;
    }

    public Throwable getCauseLastPotentialThrown() {
        return this.causeLastPotentialThrown;
    }

    public Throwable getCauseLastThrown() {
        return this.causeLastThrown;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return getMessage(false);
    }

    public String getSevenZipExceptionMessage() {
        return super.getMessage();
    }

    public void printStackTraceExtended() {
        printStackTraceExtended(System.err);
    }

    public SevenZipException(String str, Throwable th6) {
        super(str);
        initCause(th6);
    }

    private String getMessage(boolean z16) {
        if (this.causeLastThrown == null && this.causeFirstPotentialThrown == null && this.causeLastPotentialThrown == null) {
            return super.getMessage();
        }
        StringBuilder sb6 = new StringBuilder();
        printToStringBuilder("", sb6, z16);
        return sb6.toString();
    }

    public void printStackTraceExtended(PrintStream printStream) {
        synchronized (printStream) {
            printStackTraceToPrintWriter(new PrintWriter(new PrintStreamWriter(printStream)), this, null);
        }
    }

    public SevenZipException(String str) {
        super(str);
    }

    public SevenZipException(Throwable th6) {
        initCause(th6);
    }

    public void printStackTraceExtended(PrintWriter printWriter) {
        synchronized (printWriter) {
            printStackTraceToPrintWriter(printWriter, this, null);
        }
    }
}
