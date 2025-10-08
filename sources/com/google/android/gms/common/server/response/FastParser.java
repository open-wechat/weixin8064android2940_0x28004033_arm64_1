package com.google.android.gms.common.server.response;

import au0.y;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Map;
import java.util.Stack;

/* loaded from: classes11.dex */
public class FastParser<T extends FastJsonResponse> {
    private static final char[] zzwv = {'u', 'l', 'l'};
    private static final char[] zzww = {'r', 'u', 'e'};
    private static final char[] zzwx = {'r', 'u', 'e', '\"'};
    private static final char[] zzwy = {'a', 'l', 's', 'e'};
    private static final char[] zzwz = {'a', 'l', 's', 'e', '\"'};
    private static final char[] zzxa = {'\n'};
    private static final zza<Integer> zzxc = new com.google.android.gms.common.server.response.zza();
    private static final zza<Long> zzxd = new zzb();
    private static final zza<Float> zzxe = new zzc();
    private static final zza<Double> zzxf = new zzd();
    private static final zza<Boolean> zzxg = new zze();
    private static final zza<String> zzxh = new zzf();
    private static final zza<BigInteger> zzxi = new zzg();
    private static final zza<BigDecimal> zzxj = new zzh();
    private final char[] zzwq = new char[1];
    private final char[] zzwr = new char[32];
    private final char[] zzws = new char[1024];
    private final StringBuilder zzwt = new StringBuilder(32);
    private final StringBuilder zzwu = new StringBuilder(1024);
    private final Stack<Integer> zzxb = new Stack<>();

    public static class ParseException extends Exception {
        public ParseException(String str) {
            super(str);
        }

        public ParseException(String str, Throwable th6) {
            super(str, th6);
        }

        public ParseException(Throwable th6) {
            super(th6);
        }
    }

    public interface zza<O> {
        O zzh(FastParser fastParser, BufferedReader bufferedReader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zze(BufferedReader bufferedReader) throws ParseException, IOException {
        long j16;
        int iZza = zza(bufferedReader, this.zzws);
        long j17 = 0;
        if (iZza == 0) {
            return 0L;
        }
        char[] cArr = this.zzws;
        if (iZza <= 0) {
            throw new ParseException("No number to parse");
        }
        int i16 = 0;
        if (cArr[0] == '-') {
            j16 = Long.MIN_VALUE;
            i16 = 1;
        } else {
            j16 = -9223372036854775807L;
        }
        int i17 = i16;
        int i18 = 10;
        if (i16 < iZza) {
            int i19 = i16 + 1;
            int iDigit = Character.digit(cArr[i16], 10);
            if (iDigit < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            i16 = i19;
            j17 = -iDigit;
        }
        while (i16 < iZza) {
            int i26 = i16 + 1;
            int iDigit2 = Character.digit(cArr[i16], i18);
            if (iDigit2 < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            if (j17 < -922337203685477580L) {
                throw new ParseException("Number too large");
            }
            long j18 = j17 * 10;
            long j19 = iDigit2;
            if (j18 < j16 + j19) {
                throw new ParseException("Number too large");
            }
            j17 = j18 - j19;
            i16 = i26;
            i18 = 10;
        }
        if (i17 == 0) {
            return -j17;
        }
        if (i16 > 1) {
            return j17;
        }
        throw new ParseException("No digits to parse");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float zzg(BufferedReader bufferedReader) throws ParseException, IOException {
        int iZza = zza(bufferedReader, this.zzws);
        if (iZza == 0) {
            return 0.0f;
        }
        return Float.parseFloat(new String(this.zzws, 0, iZza));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double zzh(BufferedReader bufferedReader) throws ParseException, IOException {
        int iZza = zza(bufferedReader, this.zzws);
        if (iZza == 0) {
            return 0.0d;
        }
        return Double.parseDouble(new String(this.zzws, 0, iZza));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BigDecimal zzi(BufferedReader bufferedReader) throws ParseException, IOException {
        int iZza = zza(bufferedReader, this.zzws);
        if (iZza == 0) {
            return null;
        }
        return new BigDecimal(new String(this.zzws, 0, iZza));
    }

    private final char zzj(BufferedReader bufferedReader) {
        if (bufferedReader.read(this.zzwq) == -1) {
            return (char) 0;
        }
        while (Character.isWhitespace(this.zzwq[0])) {
            if (bufferedReader.read(this.zzwq) == -1) {
                return (char) 0;
            }
        }
        return this.zzwq[0];
    }

    private final void zzk(int i16) throws ParseException {
        if (this.zzxb.isEmpty()) {
            StringBuilder sb6 = new StringBuilder(46);
            sb6.append("Expected state ");
            sb6.append(i16);
            sb6.append(" but had empty stack");
            throw new ParseException(sb6.toString());
        }
        int iIntValue = this.zzxb.pop().intValue();
        if (iIntValue == i16) {
            return;
        }
        StringBuilder sb7 = new StringBuilder(46);
        sb7.append("Expected state ");
        sb7.append(i16);
        sb7.append(" but had ");
        sb7.append(iIntValue);
        throw new ParseException(sb7.toString());
    }

    public void parse(InputStream inputStream, T t16) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream), 1024);
        try {
            try {
                this.zzxb.push(0);
                char cZzj = zzj(bufferedReader);
                if (cZzj == 0) {
                    throw new ParseException("No data to parse");
                }
                if (cZzj == '[') {
                    this.zzxb.push(5);
                    Map<String, FastJsonResponse.Field<?, ?>> fieldMappings = t16.getFieldMappings();
                    if (fieldMappings.size() != 1) {
                        throw new ParseException("Object array response class must have a single Field");
                    }
                    FastJsonResponse.Field<?, ?> value = fieldMappings.entrySet().iterator().next().getValue();
                    t16.addConcreteTypeArrayInternal(value, value.getOutputFieldName(), zza(bufferedReader, value));
                } else {
                    if (cZzj != '{') {
                        StringBuilder sb6 = new StringBuilder(19);
                        sb6.append("Unexpected token: ");
                        sb6.append(cZzj);
                        throw new ParseException(sb6.toString());
                    }
                    this.zzxb.push(1);
                    zza(bufferedReader, t16);
                }
                zzk(0);
            } catch (IOException e16) {
                throw new ParseException(e16);
            }
        } finally {
            try {
                bufferedReader.close();
            } catch (IOException unused) {
            }
        }
    }

    private final int zza(BufferedReader bufferedReader, char[] cArr) throws ParseException, IOException {
        int i16;
        char cZzj = zzj(bufferedReader);
        if (cZzj == 0) {
            throw new ParseException("Unexpected EOF");
        }
        if (cZzj == ',') {
            throw new ParseException("Missing value");
        }
        if (cZzj == 'n') {
            zzb(bufferedReader, zzwv);
            return 0;
        }
        bufferedReader.mark(1024);
        if (cZzj == '\"') {
            i16 = 0;
            boolean z16 = false;
            while (i16 < cArr.length && bufferedReader.read(cArr, i16, 1) != -1) {
                char c16 = cArr[i16];
                if (Character.isISOControl(c16)) {
                    throw new ParseException("Unexpected control character while reading string");
                }
                if (c16 == '\"' && !z16) {
                    bufferedReader.reset();
                    bufferedReader.skip(i16 + 1);
                    return i16;
                }
                z16 = c16 == '\\' ? !z16 : false;
                i16++;
            }
        } else {
            cArr[0] = cZzj;
            i16 = 1;
            while (i16 < cArr.length && bufferedReader.read(cArr, i16, 1) != -1) {
                char c17 = cArr[i16];
                if (c17 == '}' || c17 == ',' || Character.isWhitespace(c17) || cArr[i16] == ']') {
                    bufferedReader.reset();
                    bufferedReader.skip(i16 - 1);
                    cArr[i16] = 0;
                    return i16;
                }
                i16++;
            }
        }
        if (i16 == cArr.length) {
            throw new ParseException("Absurdly long value");
        }
        throw new ParseException("Unexpected EOF");
    }

    private final String zzb(BufferedReader bufferedReader) throws ParseException, IOException {
        bufferedReader.mark(1024);
        char cZzj = zzj(bufferedReader);
        if (cZzj == '\"') {
            if (bufferedReader.read(this.zzwq) == -1) {
                throw new ParseException("Unexpected EOF while parsing string");
            }
            char c16 = this.zzwq[0];
            boolean z16 = false;
            do {
                if (c16 != '\"' || z16) {
                    z16 = c16 == '\\' ? !z16 : false;
                    if (bufferedReader.read(this.zzwq) == -1) {
                        throw new ParseException("Unexpected EOF while parsing string");
                    }
                    c16 = this.zzwq[0];
                }
            } while (!Character.isISOControl(c16));
            throw new ParseException("Unexpected control character while reading string");
        }
        if (cZzj == ',') {
            throw new ParseException("Missing value");
        }
        int i16 = 1;
        if (cZzj == '[') {
            this.zzxb.push(5);
            bufferedReader.mark(32);
            if (zzj(bufferedReader) != ']') {
                bufferedReader.reset();
                boolean z17 = false;
                boolean z18 = false;
                while (i16 > 0) {
                    char cZzj2 = zzj(bufferedReader);
                    if (cZzj2 == 0) {
                        throw new ParseException("Unexpected EOF while parsing array");
                    }
                    if (Character.isISOControl(cZzj2)) {
                        throw new ParseException("Unexpected control character while reading array");
                    }
                    if (cZzj2 == '\"' && !z17) {
                        z18 = !z18;
                    }
                    if (cZzj2 == '[' && !z18) {
                        i16++;
                    }
                    if (cZzj2 == ']' && !z18) {
                        i16--;
                    }
                    z17 = (cZzj2 == '\\' && z18) ? !z17 : false;
                }
            }
            zzk(5);
        } else if (cZzj != '{') {
            bufferedReader.reset();
            zza(bufferedReader, this.zzws);
        } else {
            this.zzxb.push(1);
            bufferedReader.mark(32);
            char cZzj3 = zzj(bufferedReader);
            if (cZzj3 != '}') {
                if (cZzj3 != '\"') {
                    StringBuilder sb6 = new StringBuilder(18);
                    sb6.append("Unexpected token ");
                    sb6.append(cZzj3);
                    throw new ParseException(sb6.toString());
                }
                bufferedReader.reset();
                zza(bufferedReader);
                while (zzb(bufferedReader) != null) {
                }
            }
            zzk(1);
        }
        char cZzj4 = zzj(bufferedReader);
        if (cZzj4 == ',') {
            zzk(2);
            return zza(bufferedReader);
        }
        if (cZzj4 == '}') {
            zzk(2);
            return null;
        }
        StringBuilder sb7 = new StringBuilder(18);
        sb7.append("Unexpected token ");
        sb7.append(cZzj4);
        throw new ParseException(sb7.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String zzc(BufferedReader bufferedReader) {
        return zza(bufferedReader, this.zzwr, this.zzwt, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzd(BufferedReader bufferedReader) throws ParseException, IOException {
        int i16;
        int i17;
        int iZza = zza(bufferedReader, this.zzws);
        int i18 = 0;
        if (iZza == 0) {
            return 0;
        }
        char[] cArr = this.zzws;
        if (iZza <= 0) {
            throw new ParseException("No number to parse");
        }
        if (cArr[0] == '-') {
            i16 = Integer.MIN_VALUE;
            i17 = 1;
        } else {
            i16 = -2147483647;
            i17 = 0;
        }
        int i19 = i17;
        if (i17 < iZza) {
            int i26 = i17 + 1;
            int iDigit = Character.digit(cArr[i17], 10);
            if (iDigit < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            int i27 = -iDigit;
            i17 = i26;
            i18 = i27;
        }
        while (i17 < iZza) {
            int i28 = i17 + 1;
            int iDigit2 = Character.digit(cArr[i17], 10);
            if (iDigit2 < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            if (i18 < -214748364) {
                throw new ParseException("Number too large");
            }
            int i29 = i18 * 10;
            if (i29 < i16 + iDigit2) {
                throw new ParseException("Number too large");
            }
            i18 = i29 - iDigit2;
            i17 = i28;
        }
        if (i19 == 0) {
            return -i18;
        }
        if (i17 > 1) {
            return i18;
        }
        throw new ParseException("No digits to parse");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BigInteger zzf(BufferedReader bufferedReader) throws ParseException, IOException {
        int iZza = zza(bufferedReader, this.zzws);
        if (iZza == 0) {
            return null;
        }
        return new BigInteger(new String(this.zzws, 0, iZza));
    }

    public void parse(String str, T t16) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
        try {
            parse((InputStream) byteArrayInputStream, (ByteArrayInputStream) t16);
        } finally {
            try {
                byteArrayInputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    private final String zza(BufferedReader bufferedReader) throws ParseException, IOException {
        this.zzxb.push(2);
        char cZzj = zzj(bufferedReader);
        if (cZzj == '\"') {
            this.zzxb.push(3);
            String strZzb = zzb(bufferedReader, this.zzwr, this.zzwt, null);
            zzk(3);
            if (zzj(bufferedReader) == ':') {
                return strZzb;
            }
            throw new ParseException("Expected key/value separator");
        }
        if (cZzj == ']') {
            zzk(2);
            zzk(1);
            zzk(5);
            return null;
        }
        if (cZzj == '}') {
            zzk(2);
            return null;
        }
        StringBuilder sb6 = new StringBuilder(19);
        sb6.append("Unexpected token: ");
        sb6.append(cZzj);
        throw new ParseException(sb6.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0030 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String zzb(java.io.BufferedReader r9, char[] r10, java.lang.StringBuilder r11, char[] r12) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r0 = 0
            r11.setLength(r0)
            int r1 = r10.length
            r9.mark(r1)
            r1 = r0
            r2 = r1
        La:
            int r3 = r9.read(r10)
            r4 = -1
            if (r3 == r4) goto L68
            r4 = r0
        L12:
            if (r4 >= r3) goto L60
            char r5 = r10[r4]
            boolean r6 = java.lang.Character.isISOControl(r5)
            r7 = 1
            if (r6 == 0) goto L38
            if (r12 == 0) goto L2c
            r6 = r0
        L20:
            int r8 = r12.length
            if (r6 >= r8) goto L2c
            char r8 = r12[r6]
            if (r8 != r5) goto L29
            r6 = r7
            goto L2d
        L29:
            int r6 = r6 + 1
            goto L20
        L2c:
            r6 = r0
        L2d:
            if (r6 == 0) goto L30
            goto L38
        L30:
            com.google.android.gms.common.server.response.FastParser$ParseException r9 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r10 = "Unexpected control character while reading string"
            r9.<init>(r10)
            throw r9
        L38:
            r6 = 34
            if (r5 != r6) goto L54
            if (r1 != 0) goto L54
            r11.append(r10, r0, r4)
            r9.reset()
            int r4 = r4 + r7
            long r0 = (long) r4
            r9.skip(r0)
            java.lang.String r9 = r11.toString()
            if (r2 == 0) goto L53
            java.lang.String r9 = com.google.android.gms.common.util.JsonUtils.unescapeString(r9)
        L53:
            return r9
        L54:
            r6 = 92
            if (r5 != r6) goto L5c
            r1 = r1 ^ 1
            r2 = r7
            goto L5d
        L5c:
            r1 = r0
        L5d:
            int r4 = r4 + 1
            goto L12
        L60:
            r11.append(r10, r0, r3)
            int r3 = r10.length
            r9.mark(r3)
            goto La
        L68:
            com.google.android.gms.common.server.response.FastParser$ParseException r9 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r10 = "Unexpected EOF while parsing string"
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zzb(java.io.BufferedReader, char[], java.lang.StringBuilder, char[]):java.lang.String");
    }

    private final String zza(BufferedReader bufferedReader, char[] cArr, StringBuilder sb6, char[] cArr2) throws ParseException, IOException {
        char cZzj = zzj(bufferedReader);
        if (cZzj == '\"') {
            return zzb(bufferedReader, cArr, sb6, cArr2);
        }
        if (cZzj != 'n') {
            throw new ParseException("Expected string");
        }
        zzb(bufferedReader, zzwv);
        return null;
    }

    private final void zzb(BufferedReader bufferedReader, char[] cArr) throws ParseException, IOException {
        int i16 = 0;
        while (i16 < cArr.length) {
            int i17 = bufferedReader.read(this.zzwr, 0, cArr.length - i16);
            if (i17 == -1) {
                throw new ParseException("Unexpected EOF");
            }
            for (int i18 = 0; i18 < i17; i18++) {
                if (cArr[i18 + i16] != this.zzwr[i18]) {
                    throw new ParseException("Unexpected character");
                }
            }
            i16 += i17;
        }
    }

    private final <T extends FastJsonResponse> ArrayList<T> zza(BufferedReader bufferedReader, FastJsonResponse.Field<?, ?> field) throws ParseException, IOException {
        y yVar = (ArrayList<T>) new ArrayList();
        char cZzj = zzj(bufferedReader);
        if (cZzj == ']') {
            zzk(5);
            return yVar;
        }
        if (cZzj == 'n') {
            zzb(bufferedReader, zzwv);
            zzk(5);
            return null;
        }
        if (cZzj != '{') {
            StringBuilder sb6 = new StringBuilder(19);
            sb6.append("Unexpected token: ");
            sb6.append(cZzj);
            throw new ParseException(sb6.toString());
        }
        Stack<Integer> stack = this.zzxb;
        while (true) {
            stack.push(1);
            try {
                FastJsonResponse fastJsonResponseNewConcreteTypeInstance = field.newConcreteTypeInstance();
                if (!zza(bufferedReader, fastJsonResponseNewConcreteTypeInstance)) {
                    return yVar;
                }
                yVar.add(fastJsonResponseNewConcreteTypeInstance);
                char cZzj2 = zzj(bufferedReader);
                if (cZzj2 != ',') {
                    if (cZzj2 == ']') {
                        zzk(5);
                        return yVar;
                    }
                    StringBuilder sb7 = new StringBuilder(19);
                    sb7.append("Unexpected token: ");
                    sb7.append(cZzj2);
                    throw new ParseException(sb7.toString());
                }
                if (zzj(bufferedReader) != '{') {
                    throw new ParseException("Expected start of next object in array");
                }
                stack = this.zzxb;
            } catch (IllegalAccessException e16) {
                throw new ParseException("Error instantiating inner object", e16);
            } catch (InstantiationException e17) {
                throw new ParseException("Error instantiating inner object", e17);
            }
        }
    }

    private final <O> ArrayList<O> zza(BufferedReader bufferedReader, zza<O> zzaVar) throws ParseException, IOException {
        char cZzj = zzj(bufferedReader);
        if (cZzj == 'n') {
            zzb(bufferedReader, zzwv);
            return null;
        }
        if (cZzj != '[') {
            throw new ParseException("Expected start of array");
        }
        this.zzxb.push(5);
        ArrayList<O> arrayList = new ArrayList<>();
        while (true) {
            bufferedReader.mark(1024);
            char cZzj2 = zzj(bufferedReader);
            if (cZzj2 == 0) {
                throw new ParseException("Unexpected EOF");
            }
            if (cZzj2 != ',') {
                if (cZzj2 == ']') {
                    zzk(5);
                    return arrayList;
                }
                bufferedReader.reset();
                arrayList.add(zzaVar.zzh(this, bufferedReader));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0106, code lost:
    
        zzk(1);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02b3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0295 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean zza(java.io.BufferedReader r17, com.google.android.gms.common.server.response.FastJsonResponse r18) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 738
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zza(java.io.BufferedReader, com.google.android.gms.common.server.response.FastJsonResponse):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zza(BufferedReader bufferedReader, boolean z16) throws ParseException, IOException {
        while (true) {
            char cZzj = zzj(bufferedReader);
            if (cZzj != '\"') {
                if (cZzj == 'f') {
                    zzb(bufferedReader, z16 ? zzwz : zzwy);
                    return false;
                }
                if (cZzj == 'n') {
                    zzb(bufferedReader, zzwv);
                    return false;
                }
                if (cZzj == 't') {
                    zzb(bufferedReader, z16 ? zzwx : zzww);
                    return true;
                }
                StringBuilder sb6 = new StringBuilder(19);
                sb6.append("Unexpected token: ");
                sb6.append(cZzj);
                throw new ParseException(sb6.toString());
            }
            if (z16) {
                throw new ParseException("No boolean value found in string");
            }
            z16 = true;
        }
    }
}
