package org.chromium.base;

import android.text.TextUtils;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.build.annotations.MainDex;

@MainDex
/* loaded from: classes11.dex */
public abstract class CommandLine {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String SWITCH_PREFIX = "--";
    private static final String SWITCH_TERMINATOR = "--";
    private static final String SWITCH_VALUE_SEPARATOR = "=";
    private static final String TAG = "CommandLine";
    private static final AtomicReference<CommandLine> sCommandLine = new AtomicReference<>();

    /* loaded from: classes10.dex */
    public static class JavaCommandLine extends CommandLine {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private ArrayList<String> mArgs;
        private int mArgsBegin;
        private HashMap<String, String> mSwitches;

        public JavaCommandLine(String[] strArr) {
            String str;
            super();
            this.mSwitches = new HashMap<>();
            ArrayList<String> arrayList = new ArrayList<>();
            this.mArgs = arrayList;
            this.mArgsBegin = 1;
            if (strArr == null || strArr.length == 0 || (str = strArr[0]) == null) {
                arrayList.add("");
            } else {
                arrayList.add(str);
                appendSwitchesInternal(strArr, 1);
            }
        }

        private void appendSwitchesInternal(String[] strArr, int i16) {
            boolean z16 = true;
            for (String str : strArr) {
                if (i16 > 0) {
                    i16--;
                } else {
                    if (str.equals("--")) {
                        z16 = false;
                    }
                    if (z16 && str.startsWith("--")) {
                        String[] strArrSplit = str.split(CommandLine.SWITCH_VALUE_SEPARATOR, 2);
                        appendSwitchWithValue(strArrSplit[0].substring(2), strArrSplit.length > 1 ? strArrSplit[1] : null);
                    } else {
                        this.mArgs.add(str);
                    }
                }
            }
        }

        @Override // org.chromium.base.CommandLine
        public void appendSwitch(String str) {
            appendSwitchWithValue(str, null);
        }

        @Override // org.chromium.base.CommandLine
        public void appendSwitchWithValue(String str, String str2) {
            this.mSwitches.put(str, str2 == null ? "" : str2);
            String str3 = "--" + str;
            if (str2 != null && !str2.isEmpty()) {
                str3 = str3 + CommandLine.SWITCH_VALUE_SEPARATOR + str2;
            }
            ArrayList<String> arrayList = this.mArgs;
            int i16 = this.mArgsBegin;
            this.mArgsBegin = i16 + 1;
            arrayList.add(i16, str3);
        }

        @Override // org.chromium.base.CommandLine
        public void appendSwitchesAndArguments(String[] strArr) {
            appendSwitchesInternal(strArr, 0);
        }

        @Override // org.chromium.base.CommandLine
        public String[] getCommandLineArguments() {
            ArrayList<String> arrayList = this.mArgs;
            return (String[]) arrayList.toArray(new String[arrayList.size()]);
        }

        @Override // org.chromium.base.CommandLine
        public String getSwitchValue(String str) {
            String str2 = this.mSwitches.get(str);
            if (str2 == null || str2.isEmpty()) {
                return null;
            }
            return str2;
        }

        @Override // org.chromium.base.CommandLine
        public Map<String, String> getSwitches() {
            return new HashMap(this.mSwitches);
        }

        @Override // org.chromium.base.CommandLine
        public boolean hasSwitch(String str) {
            return this.mSwitches.containsKey(str);
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0046  */
        @Override // org.chromium.base.CommandLine
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void removeSwitch(java.lang.String r5) {
            /*
                r4 = this;
                java.util.HashMap<java.lang.String, java.lang.String> r0 = r4.mSwitches
                r0.remove(r5)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "--"
                r0.<init>(r1)
                r0.append(r5)
                java.lang.String r5 = r0.toString()
                int r0 = r4.mArgsBegin
                int r0 = r0 + (-1)
            L17:
                if (r0 <= 0) goto L54
                java.util.ArrayList<java.lang.String> r1 = r4.mArgs
                java.lang.Object r1 = r1.get(r0)
                java.lang.String r1 = (java.lang.String) r1
                boolean r1 = r1.equals(r5)
                if (r1 != 0) goto L46
                java.util.ArrayList<java.lang.String> r1 = r4.mArgs
                java.lang.Object r1 = r1.get(r0)
                java.lang.String r1 = (java.lang.String) r1
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r5)
                java.lang.String r3 = "="
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                boolean r1 = r1.startsWith(r2)
                if (r1 == 0) goto L51
            L46:
                int r1 = r4.mArgsBegin
                int r1 = r1 + (-1)
                r4.mArgsBegin = r1
                java.util.ArrayList<java.lang.String> r1 = r4.mArgs
                r1.remove(r0)
            L51:
                int r0 = r0 + (-1)
                goto L17
            L54:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.chromium.base.CommandLine.JavaCommandLine.removeSwitch(java.lang.String):void");
        }
    }

    public static class NativeCommandLine extends CommandLine {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        public NativeCommandLine(String[] strArr) {
            super();
            CommandLineJni.get().init(strArr);
        }

        @Override // org.chromium.base.CommandLine
        public void appendSwitch(String str) {
            CommandLineJni.get().appendSwitch(str);
        }

        @Override // org.chromium.base.CommandLine
        public void appendSwitchWithValue(String str, String str2) {
            Natives natives = CommandLineJni.get();
            if (str2 == null) {
                str2 = "";
            }
            natives.appendSwitchWithValue(str, str2);
        }

        @Override // org.chromium.base.CommandLine
        public void appendSwitchesAndArguments(String[] strArr) {
            CommandLineJni.get().appendSwitchesAndArguments(strArr);
        }

        @Override // org.chromium.base.CommandLine
        public void destroy() {
            throw new IllegalStateException("Can't destroy native command line after startup");
        }

        @Override // org.chromium.base.CommandLine
        public String[] getCommandLineArguments() {
            return null;
        }

        @Override // org.chromium.base.CommandLine
        public String getSwitchValue(String str) {
            return CommandLineJni.get().getSwitchValue(str);
        }

        @Override // org.chromium.base.CommandLine
        public Map<String, String> getSwitches() {
            HashMap map = new HashMap();
            String[] switchesFlattened = CommandLineJni.get().getSwitchesFlattened();
            for (int i16 = 0; i16 < switchesFlattened.length; i16 += 2) {
                map.put(switchesFlattened[i16], switchesFlattened[i16 + 1]);
            }
            return map;
        }

        @Override // org.chromium.base.CommandLine
        public boolean hasSwitch(String str) {
            return CommandLineJni.get().hasSwitch(str);
        }

        @Override // org.chromium.base.CommandLine
        public boolean isNativeImplementation() {
            return true;
        }

        @Override // org.chromium.base.CommandLine
        public void removeSwitch(String str) {
            CommandLineJni.get().removeSwitch(str);
        }
    }

    public interface Natives {
        void appendSwitch(String str);

        void appendSwitchWithValue(String str, String str2);

        void appendSwitchesAndArguments(String[] strArr);

        String getSwitchValue(String str);

        String[] getSwitchesFlattened();

        boolean hasSwitch(String str);

        void init(String[] strArr);

        void removeSwitch(String str);
    }

    private CommandLine() {
    }

    public static void enableNativeProxy() {
        sCommandLine.set(new NativeCommandLine(getJavaSwitchesOrNull()));
    }

    public static CommandLine getInstance() {
        return sCommandLine.get();
    }

    public static String[] getJavaSwitchesOrNull() {
        CommandLine commandLine = sCommandLine.get();
        if (commandLine != null) {
            return commandLine.getCommandLineArguments();
        }
        return null;
    }

    public static void init(String[] strArr) {
        setInstance(new JavaCommandLine(strArr));
    }

    public static void initFromFile(String str) throws IOException {
        char[] fileAsUtf8 = readFileAsUtf8(str);
        String[] strArr = fileAsUtf8 == null ? null : tokenizeQuotedArguments(fileAsUtf8);
        init(strArr);
        if (strArr != null) {
            Log.i(TAG, "COMMAND-LINE FLAGS: %s (from %s)", Arrays.toString(strArr), str);
        }
    }

    public static boolean isInitialized() {
        return sCommandLine.get() != null;
    }

    private static char[] readFileAsUtf8(String str) throws IOException {
        File file = new File(str);
        try {
            FileReader fileReader = new FileReader(file);
            try {
                char[] cArr = new char[(int) file.length()];
                char[] cArrCopyOfRange = Arrays.copyOfRange(cArr, 0, fileReader.read(cArr));
                fileReader.close();
                return cArrCopyOfRange;
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static void resetForTesting() {
        setInstance(null);
    }

    private static void setInstance(CommandLine commandLine) {
        CommandLine andSet = sCommandLine.getAndSet(commandLine);
        if (andSet != null) {
            andSet.destroy();
        }
    }

    public static String[] tokenizeQuotedArguments(char[] cArr) {
        if (cArr.length > 98304) {
            throw new RuntimeException("Flags file too big: " + cArr.length);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb6 = null;
        char c16 = 0;
        for (char c17 : cArr) {
            if ((c16 == 0 && (c17 == '\'' || c17 == '\"')) || c17 == c16) {
                if (sb6 == null || sb6.length() <= 0 || sb6.charAt(sb6.length() - 1) != '\\') {
                    c16 = c16 == 0 ? c17 : (char) 0;
                } else {
                    sb6.setCharAt(sb6.length() - 1, c17);
                }
            } else if (c16 != 0 || !Character.isWhitespace(c17)) {
                if (sb6 == null) {
                    sb6 = new StringBuilder();
                }
                sb6.append(c17);
            } else if (sb6 != null) {
                arrayList.add(sb6.toString());
                sb6 = null;
            }
        }
        if (sb6 != null) {
            if (c16 != 0) {
                Log.w(TAG, "Unterminated quoted string: %s", sb6);
            }
            arrayList.add(sb6.toString());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public abstract void appendSwitch(String str);

    public abstract void appendSwitchWithValue(String str, String str2);

    public abstract void appendSwitchesAndArguments(String[] strArr);

    public void destroy() {
    }

    public abstract String[] getCommandLineArguments();

    public abstract String getSwitchValue(String str);

    public String getSwitchValue(String str, String str2) {
        String switchValue = getSwitchValue(str);
        return TextUtils.isEmpty(switchValue) ? str2 : switchValue;
    }

    public abstract Map getSwitches();

    public abstract boolean hasSwitch(String str);

    public boolean isNativeImplementation() {
        return false;
    }

    public abstract void removeSwitch(String str);
}
