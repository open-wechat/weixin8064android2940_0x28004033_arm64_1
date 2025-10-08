package ly0;

import com.tencent.stubs.logger.Log;
import iy0.i;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import ny0.e;

/* loaded from: classes11.dex */
public class a {
    public static int b(File file, File file2, File file3, File file4) {
        try {
            return new a().a(file, file2, file3, file4);
        } catch (Exception e16) {
            Log.i("HdiffApk-MMPatchMerge", "applyPatch, e = " + e16);
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0160 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0177 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(java.io.File r18, java.io.File r19, int r20, int r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ly0.a.d(java.io.File, java.io.File, int, int):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(2:135|3)|(7:131|4|139|5|133|6|7)|(3:129|8|9)|137|13|14|(9:127|15|16|(1:18)(1:19)|20|(2:125|21)|(2:121|25)|(2:115|29)|33)|83|84|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x017d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x017e, code lost:
    
        r6 = "plan.clearData(), e = ";
        r5 = "bufferedInputStream.close(), e = ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0185, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0186, code lost:
    
        r6 = "plan.clearData(), e = ";
        r5 = "bufferedInputStream.close(), e = ";
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0213 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x024d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x027b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0264 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0248  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int e(java.lang.String r22, java.lang.String r23, java.lang.String r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 664
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ly0.a.e(java.lang.String, java.lang.String, java.lang.String):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [iy0.i] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static void f(e eVar, File file, File file2) throws Throwable {
        ?? r16 = 0;
        i iVar = null;
        try {
            try {
                try {
                    i iVar2 = new i(file2, eVar.f315301c);
                    try {
                        new ArrayList();
                        r16 = 32768;
                        iy0.c.a(eVar.f315299a, file, iVar2, false, 32768);
                        iVar2.close();
                    } catch (Exception e16) {
                        e = e16;
                        iVar = iVar2;
                        Log.i("HdiffApk-MMPatchMerge", "writeDeltaFriendlyOldFile, e = " + e);
                        iVar.close();
                        r16 = iVar;
                    } catch (Throwable th6) {
                        th = th6;
                        r16 = iVar2;
                        try {
                            r16.close();
                        } catch (Exception unused) {
                        }
                        throw th;
                    }
                } catch (Exception e17) {
                    e = e17;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:(5:55|56|350|57|(1:59)(26:60|(1:68)(1:73)|312|74|(2:334|76)(1:82)|83|336|84|85|383|86|(12:389|88|89|363|90|357|94|98|320|99|103|400)(25:109|395|110|111|393|112|113|314|114|115|328|116|318|117|(23:119|367|120|(1:122)|127|128|361|129|130|131|(2:140|141)(2:144|145)|146|147|346|148|348|152|156|359|157|161|282|283)(1:125)|126|127|128|361|129|130|131|(15:133|134|136|140|141|146|147|346|148|348|152|156|359|157|161)(13:136|140|141|146|147|346|148|348|152|156|359|157|161)|282|283)|180|187|326|258|(1:260)|(1:262)|(1:264)|(2:343|266)|(2:337|271)|275|(2:352|277)|281|282|283))(1:65)|312|74|(0)(0)|83|336|84|85|383|86|(0)(0)|180|187|282|283) */
    /* JADX WARN: Can't wrap try/catch for region: R(19:109|395|110|111|393|112|113|(7:314|114|115|328|116|318|117)|(23:119|367|120|(1:122)|127|128|361|129|130|131|(2:140|141)(2:144|145)|146|147|346|148|348|152|156|359|157|161|282|283)(1:125)|126|127|128|361|129|130|131|(15:133|134|136|140|141|146|147|346|148|348|152|156|359|157|161)(13:136|140|141|146|147|346|148|348|152|156|359|157|161)|282|283) */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x03d7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x03d8, code lost:
    
        r2 = r37;
        r8 = 0;
        r7 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0408, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0409, code lost:
    
        r2 = r37;
        r20 = r7;
        r3 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0410, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0411, code lost:
    
        r2 = r37;
        r20 = r7;
        r3 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0417, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0418, code lost:
    
        r2 = r37;
        r20 = r7;
        r3 = r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x056b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0559 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x019f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:337:0x050f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0500 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0521 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x054a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:389:0x022e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0178 A[Catch: all -> 0x0180, Exception -> 0x0428, TRY_LEAVE, TryCatch #43 {Exception -> 0x0428, blocks: (B:57:0x015f, B:68:0x0178, B:74:0x0188, B:76:0x019f, B:83:0x01e8, B:82:0x01d3), top: B:350:0x015f }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d3 A[Catch: all -> 0x0421, Exception -> 0x0428, TRY_ENTER, TryCatch #1 {all -> 0x0421, blocks: (B:74:0x0188, B:83:0x01e8, B:84:0x01ea, B:82:0x01d3), top: B:312:0x0188 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(java.io.File r38, java.io.File r39, java.io.File r40, java.io.File r41) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ly0.a.a(java.io.File, java.io.File, java.io.File, java.io.File):int");
    }

    public final void c(DataInputStream dataInputStream) throws IOException {
        if (dataInputStream != null) {
            try {
                dataInputStream.close();
            } catch (Exception e16) {
                Log.i("HdiffApk-MMPatchMerge", "closeDataInputStream e = " + e16);
            }
        }
    }
}
