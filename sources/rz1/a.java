package rz1;

import com.tencent.cso.CsoLoader;
import com.tencent.mm.plugin.facedetect.FaceProNative;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.u6;
import com.tencent.mm.vfs.z7;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wk5.n0;

/* loaded from: classes8.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ int f351063d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i16, Continuation continuation) {
        super(2, continuation);
        this.f351063d = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f351063d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a aVar = (a) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int i16;
        String line;
        String string;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (!b.f351067b) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("tpcs");
            Object obj2 = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/plugin/facedetectaction/model/DevSecurityScan", "loadLibrary", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            ie0.a.f(obj2, "com/tencent/mm/plugin/facedetectaction/model/DevSecurityScan", "loadLibrary", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            b.f351067b = true;
        }
        int i17 = this.f351063d;
        if ((i17 & 1) == 0) {
            r4 r4VarG = r4.G();
            int i18 = -1;
            int i19 = r4VarG != null ? r4VarG.getInt("PAY_DEV_SE_01", -1) : -1;
            r4 r4VarG2 = r4.G();
            String str = "";
            if (r4VarG2 != null && (string = r4VarG2.getString("PAY_DEV_SE_02", "")) != null) {
                str = string;
            }
            if (i19 != -1) {
                c.f351068a = i19;
                c.f351070c = str;
                i18 = 0;
            }
            c.f351069b = i18;
            if (i18 != 0) {
                try {
                    b bVar = b.f351066a;
                    r6 r6Var = new r6(z7.a(bVar.a("\fSQL@\fPFOE\fNBSP")));
                    if (!r6Var.m()) {
                        i16 = -2;
                    } else if (r6Var.h()) {
                        String strA = bVar.a("OJAKLVGJMJ");
                        String strA2 = bVar.a("\f[\u001b\u0015\f");
                        String strA3 = bVar.a("\f[\u001b\u0015|\u0015\u0017\f");
                        u6 u6Var = new u6(r6Var);
                        try {
                            Reader inputStreamReader = new InputStreamReader(u6Var, wk5.c.f393260a);
                            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                            do {
                                try {
                                    line = bufferedReader.readLine();
                                    if (line == null) {
                                        ai5.b.a(bufferedReader, null);
                                        ai5.b.a(u6Var, null);
                                        break;
                                    }
                                    if (n0.y(line, strA, true) || n0.y(line, strA2, true)) {
                                        break;
                                    }
                                } finally {
                                }
                            } while (!n0.y(line, strA3, true));
                            c.f351068a = 1;
                            List listE = new wk5.t("\\s+").e(line, 0);
                            String strE0 = listE.size() >= 6 ? (String) listE.get(5) : null;
                            if (strE0 == null) {
                                ArrayList arrayList2 = new ArrayList(14);
                                for (int i26 = 0; i26 < 14; i26++) {
                                    arrayList2.add(Character.valueOf((char) ("OJAKLVGJMJ|[\u001b\u0015".charAt(i26) ^ '#')));
                                }
                                strE0 = ph5.n0.e0(arrayList2, "", null, null, 0, null, null, 62, null);
                            }
                            c.f351070c = strE0;
                            ai5.b.a(bufferedReader, null);
                            ai5.b.a(u6Var, null);
                            i16 = 0;
                        } finally {
                        }
                    } else {
                        i16 = -3;
                    }
                } catch (Exception e16) {
                    m2.n("ScanEngine01", e16, "DoScan failed!", new Object[0]);
                    i16 = -4;
                }
                c.f351069b = i16;
                if (i16 == 0) {
                    r4 r4VarG3 = r4.G();
                    if (r4VarG3 != null) {
                        r4VarG3.putInt("PAY_DEV_SE_01", c.f351068a);
                    }
                    r4 r4VarG4 = r4.G();
                    if (r4VarG4 != null) {
                        r4VarG4.putString("PAY_DEV_SE_02", c.f351070c);
                    }
                }
            }
        }
        if ((i17 & 16) == 0 && c.f351068a != 1) {
            int iCheckByNative = FaceProNative.checkByNative();
            if (iCheckByNative == 1) {
                String vAScanResult = FaceProNative.getVAScanResult();
                kotlin.jvm.internal.o.f(vAScanResult, "getVAScanResult(...)");
                e0.f351084c = vAScanResult;
                e0.f351082a = 1;
                e0.f351083b = 0;
            } else {
                e0.f351082a = 0;
                e0.f351083b = iCheckByNative;
            }
        }
        return f0.f319900a;
    }
}
