package nz4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;
import com.tencent.mm.ui.chatting.uic.file.FileQBUIC;
import com.tencent.mm.ui.tools.ShowImageUI;
import com.tencent.mm.ui.widget.progress.RoundProgressBtn;
import com.tencent.mm.vfs.w6;
import gf5.vz;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import nt0.s9;
import vj.j8;
import wq4.r30;

/* loaded from: classes13.dex */
public final class v extends ob3.a {

    /* renamed from: d */
    public final oh5.g f315764d;

    /* renamed from: e */
    public boolean f315765e;

    /* renamed from: f */
    public boolean f315766f;

    /* renamed from: g */
    public final View.OnClickListener f315767g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f315764d = oh5.h.a(new u(this));
        this.f315767g = new l(this);
    }

    public static final void I3(v vVar) {
        String str;
        jy4.e eVarK3 = vVar.K3();
        String str2 = eVarK3 != null ? eVarK3.E : null;
        jy4.e eVarK32 = vVar.K3();
        if (eVarK32 == null || (str = eVarK32.f284748w) == null) {
            str = "";
        }
        jy4.e eVarK33 = vVar.K3();
        if (eVarK33 != null) {
            eVarK33.I = true;
        }
        bs.v vVar2 = (bs.v) bv4.n0.c(bs.v.class);
        AppCompatActivity activity = vVar.getActivity();
        ((as.a) vVar2).getClass();
        com.tencent.mm.pluginsdk.ui.tools.f.n(activity, str2, str, 1, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J3() {
        /*
            Method dump skipped, instructions count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nz4.v.J3():void");
    }

    public final jy4.e K3() {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            return (jy4.e) fVarD3.getState();
        }
        return null;
    }

    public final String L3() {
        g73.f fVar;
        String string;
        jy4.e eVarK3 = K3();
        if (eVarK3 == null || (fVar = eVarK3.f284737i) == null || (string = fVar.getString(fVar.f236587d + 13)) == null) {
            return "";
        }
        rn0.q qVarU = rn0.q.u(string);
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppAttachDownLoadUtil", "parse content error?? content:%s", string);
            return "";
        }
        bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
        String str = qVarU.f347455n;
        ((as.a) vVar).getClass();
        String strG = com.tencent.mm.pluginsdk.ui.tools.f.g(str);
        kotlin.jvm.internal.o.f(strG, "getMimeTypeByExt(...)");
        return strG;
    }

    public final hl.v M3() {
        return (hl.v) ((oh5.n) this.f315764d).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N3(long r7) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nz4.v.N3(long):void");
    }

    public final boolean O3() {
        String str;
        jy4.e eVarK3 = K3();
        if (eVarK3 == null || (str = eVarK3.E) == null) {
            return true;
        }
        if (w6.k(str)) {
            M3().b().setVisibility(8);
            return true;
        }
        P3();
        jy4.e eVarK32 = K3();
        Integer numValueOf = eVarK32 != null ? Integer.valueOf(eVarK32.f284734f) : null;
        if (numValueOf == null || numValueOf.intValue() != 3) {
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("resLoadFailed", true);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null) {
            return false;
        }
        baseMvvmActivityC3.setResult(-1, intent);
        baseMvvmActivityC3.finish();
        return false;
    }

    public final void P3() {
        hl.v vVarM3 = M3();
        if (vVarM3.f263004q == null) {
            vVarM3.f263004q = (LinearLayout) vVarM3.f262988a.findViewById(R.id.d3k);
        }
        vVarM3.f263004q.setVisibility(0);
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.v(new jy4.v(5, 0, 2, null));
        }
        M3().q().setVisibility(8);
    }

    public final void Q3() {
        M3().f().setBackgroundResource(R.drawable.jy);
        M3().f().setTextColor(u3.j.b(getContext(), R.color.aax));
    }

    public final boolean R3() throws Throwable {
        String strQ;
        jy4.e eVarK3 = K3();
        if (eVarK3 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FileDownLoadBasicUIC", "openByTing: downloadState is null", null);
            return true;
        }
        if (eVarK3.f284740o) {
            strQ = eVarK3.f284750y;
            if (strQ == null) {
                strQ = w6.q(eVarK3.E);
            }
        } else {
            strQ = eVarK3.f284750y;
        }
        if (!(eVarK3.E.length() == 0)) {
            if (!(eVarK3.f284748w.length() == 0)) {
                if (!(eVarK3.f284747v.length() == 0)) {
                    if (!(strQ == null || strQ.length() == 0)) {
                        String str = eVarK3.E;
                        String str2 = eVarK3.f284748w;
                        String str3 = eVarK3.f284747v;
                        boolean zDa = ((pa0.f2) ((j8) bv4.n0.c(j8.class))).da(str2);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadBasicUIC", "openByTing: canOpenByTing: " + zDa + ", filePath: " + str + ", fileExt: " + str2 + ", fileName: " + str3 + ", fileMd5: " + strQ, null);
                        if (!zDa) {
                            return true;
                        }
                        vz vzVarAa = ((pa0.f2) ((j8) bv4.n0.c(j8.class))).aa(str, str2, str3, strQ);
                        x74.e eVar = new x74.e(null, 0, 0, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388607, null);
                        eVar.f421297c = 1300;
                        eVar.f421298d = false;
                        jy4.e eVarK32 = K3();
                        i8 i8Var = eVarK32 != null ? eVarK32.f284733e : null;
                        String strV0 = i8Var != null ? i8Var.V0() : null;
                        if (i8Var != null) {
                            x74.f fVar = eVar.f421313s;
                            Map map = fVar.f421321d;
                            int i16 = yy0.t1.f440489a;
                            map.put("chat", strV0 == null ? "" : strV0);
                            String strR = com.tencent.mm.ui.chatting.viewitems.a0.r(i8Var, d3.E4(strV0), false);
                            fVar.f421321d.put("sourceuser", strR != null ? strR : "");
                        }
                        if (!((pa0.f2) ((j8) bv4.n0.c(j8.class))).sa(vzVarAa, eVar)) {
                            return true;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadBasicUIC", "openByTing", null);
                        return false;
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FileDownLoadBasicUIC", "openByTing: Invalid file data - path: " + eVarK3.E + ", ext: " + eVarK3.f284748w + ", name: " + eVarK3.f284747v + ", md5: " + strQ, null);
        return true;
    }

    public final boolean S3(boolean z16) {
        i8 i8Var;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        FileQBUIC fileQBUIC = (FileQBUIC) d05.z.f207384a.a(activity).a(FileQBUIC.class);
        fileQBUIC.getClass();
        r30 r30Var = new r30();
        byte[] byteArrayExtra = fileQBUIC.getIntent().getByteArrayExtra("key_multi_task_common_info");
        if (byteArrayExtra != null) {
            try {
                r30Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.File.FileQBUIC", e16, "", new Object[0]);
            }
        }
        jy4.e eVarI3 = fileQBUIC.I3();
        if (eVarI3 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FileQBUIC", "msgId is null", null);
            return false;
        }
        long j16 = eVarI3.f284735g;
        jy4.e eVarI32 = fileQBUIC.I3();
        if (eVarI32 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FileQBUIC", "sence is null", null);
            return false;
        }
        int i16 = eVarI32.f284739n;
        jy4.e eVarI33 = fileQBUIC.I3();
        Boolean boolValueOf = (eVarI33 == null || (i8Var = eVarI33.f284733e) == null) ? null : Boolean.valueOf(s9.z(i8Var));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileQBUIC", "shareForbidden: " + boolValueOf, null);
        jy4.e eVarI34 = fileQBUIC.I3();
        String str = eVarI34 != null ? eVarI34.f284736h : null;
        jy4.e eVarI35 = fileQBUIC.I3();
        String str2 = eVarI35 != null ? eVarI35.E : null;
        jy4.e eVarI36 = fileQBUIC.I3();
        String str3 = eVarI36 != null ? eVarI36.f284748w : null;
        jy4.e eVarI37 = fileQBUIC.I3();
        String str4 = eVarI37 != null ? eVarI37.f284747v : null;
        bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
        boolean zB = kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE);
        ((as.a) vVar).getClass();
        return com.tencent.mm.pluginsdk.ui.tools.f.l(j16, str, zB, str2, str3, str4, i16, r30Var, z16);
    }

    public final void T3() {
        jy4.e eVarK3 = K3();
        String str = eVarK3 != null ? eVarK3.E : null;
        jy4.e eVarK32 = K3();
        Integer numValueOf = eVarK32 != null ? Integer.valueOf(eVarK32.f284734f) : null;
        jy4.e eVarK33 = K3();
        Long lValueOf = eVarK33 != null ? Long.valueOf(eVarK33.f284735g) : null;
        jy4.e eVarK34 = K3();
        String str2 = eVarK34 != null ? eVarK34.f284736h : null;
        jy4.e eVarK35 = K3();
        String str3 = eVarK35 != null ? eVarK35.f284748w : null;
        jy4.e eVarK36 = K3();
        String str4 = eVarK36 != null ? eVarK36.f284747v : null;
        if (!(str == null || str.length() == 0)) {
            if (!(lValueOf == null)) {
                int i16 = (numValueOf != null && numValueOf.intValue() == 1) ? 7 : 1;
                bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
                AppCompatActivity activity = getActivity();
                long jLongValue = lValueOf.longValue();
                ((as.a) vVar).getClass();
                com.tencent.mm.pluginsdk.ui.tools.f.k(activity, jLongValue, str2, str, str3, str4, i16);
                M3().f().setEnabled(false);
                M3().g().setEnabled(false);
                jy4.e eVarK37 = K3();
                if (eVarK37 != null) {
                    eVarK37.f284732J = true;
                    return;
                }
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FileDownLoadBasicUIC", "open fail, field fileFullPath or msgId is null", null);
    }

    public final void U3(int i16) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.File.FileDownLoadBasicUIC", "open by other way visible: " + i16, null);
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.v(new jy4.j(i16));
        }
    }

    public final void V3(int i16) {
        ft4.f fVarD3;
        LinearLayout linearLayoutE = M3().e();
        kotlin.jvm.internal.o.f(linearLayoutE, "getDownloadMoreOpenWaysLl(...)");
        if ((i16 != 8 || linearLayoutE.getVisibility() != 8) && i16 == 0) {
            linearLayoutE.getVisibility();
        }
        RoundProgressBtn roundProgressBtnR = M3().r();
        kotlin.jvm.internal.o.f(roundProgressBtnR, "getRoundProgress(...)");
        if (i16 != roundProgressBtnR.getVisibility()) {
            Integer numValueOf = Integer.valueOf(i16);
            int i17 = yy0.t1.f440489a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadBasicUIC", "setRoundProgressBar %s %s", numValueOf, new yy0.s1());
            roundProgressBtnR.setVisibility(i16);
            if (i16 == 0 && (fVarD3 = D3()) != null) {
                fVarD3.v(new jy4.s(-1));
            }
        }
        b4();
    }

    public final void W3() {
        jy4.e eVarK3 = K3();
        String str = eVarK3 != null ? eVarK3.E : null;
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FileDownLoadBasicUIC", "fileModel?.fullFilePath is null", null);
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) ShowImageUI.class);
        intent.putExtra("key_message_id", eVarK3 != null ? Long.valueOf(eVarK3.f284735g) : null);
        intent.putExtra("key_message_talker", eVarK3 != null ? eVarK3.f284736h : null);
        intent.putExtra("key_image_path", eVarK3 != null ? eVarK3.E : null);
        intent.putExtra("key_favorite", true);
        if (getIntent().hasExtra("jumpChat")) {
            intent.putExtra("jumpChat", getIntent().getBundleExtra("jumpChat"));
        }
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(baseMvvmActivityC3, arrayList.toArray(), "com/tencent/mm/ui/chatting/uic/file/FileDownLoadBasicUIC", "showFileImage", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            baseMvvmActivityC3.startActivity((Intent) arrayList.get(0));
            ie0.a.f(baseMvvmActivityC3, "com/tencent/mm/ui/chatting/uic/file/FileDownLoadBasicUIC", "showFileImage", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            baseMvvmActivityC3.finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void X3() {
        /*
            r4 = this;
            hl.v r0 = r4.M3()
            android.widget.TextView r0 = r0.c()
            r1 = 0
            r0.setVisibility(r1)
            jy4.e r2 = r4.K3()
            if (r2 == 0) goto L2c
            java.lang.String r2 = r2.f284747v
            if (r2 == 0) goto L2c
            int r3 = r2.length()
            if (r3 <= 0) goto L1d
            r1 = 1
        L1d:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L28
            goto L29
        L28:
            r2 = 0
        L29:
            if (r2 == 0) goto L2c
            goto L33
        L2c:
            r1 = 2131772899(0x7f1045e3, float:1.917717E38)
            java.lang.String r2 = r4.getString(r1)
        L33:
            r0.setText(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nz4.v.X3():void");
    }

    public final void Y3() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadBasicUIC", "[ImageGalleryUI] showImage", null);
        jy4.e eVarK3 = K3();
        Intent intent = new Intent(getContext(), (Class<?>) ImageGalleryUI.class);
        intent.putExtra("img_gallery_msg_id", eVarK3 != null ? Long.valueOf(eVarK3.f284735g) : null);
        intent.putExtra("img_gallery_talker", eVarK3 != null ? eVarK3.f284736h : null);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(baseMvvmActivityC3, arrayList.toArray(), "com/tencent/mm/ui/chatting/uic/file/FileDownLoadBasicUIC", "showImage", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            baseMvvmActivityC3.startActivity((Intent) arrayList.get(0));
            ie0.a.f(baseMvvmActivityC3, "com/tencent/mm/ui/chatting/uic/file/FileDownLoadBasicUIC", "showImage", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            baseMvvmActivityC3.finish();
            baseMvvmActivityC3.overridePendingTransition(0, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a4(java.lang.String r5, int r6) {
        /*
            r4 = this;
            boolean r0 = r4.O3()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L18
            ft4.f r0 = r4.D3()
            if (r0 == 0) goto L16
            jy4.r r3 = new jy4.r
            r3.<init>()
            r0.v(r3)
        L16:
            r0 = r1
            goto L19
        L18:
            r0 = r2
        L19:
            if (r0 == 0) goto L1c
            return r1
        L1c:
            if (r5 != 0) goto L20
            r5 = r2
            goto L24
        L20:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.G0(r5)
        L24:
            if (r5 == 0) goto L4a
            if (r6 == 0) goto L37
            r5 = 2
            if (r6 == r5) goto L33
            r5 = 6
            if (r6 == r5) goto L37
            r5 = 74
            if (r6 == r5) goto L37
            goto L3a
        L33:
            r4.Y3()
            goto L3a
        L37:
            r4.W3()
        L3a:
            ft4.f r5 = r4.D3()
            if (r5 == 0) goto L48
            jy4.r r6 = new jy4.r
            r6.<init>()
            r5.v(r6)
        L48:
            r5 = r1
            goto L4b
        L4a:
            r5 = r2
        L4b:
            if (r5 == 0) goto L4e
            return r1
        L4e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: nz4.v.a4(java.lang.String, int):boolean");
    }

    public final void b4() {
        RoundProgressBtn roundProgressBtnR = M3().r();
        kotlin.jvm.internal.o.f(roundProgressBtnR, "getRoundProgress(...)");
        Button buttonB = M3().b();
        kotlin.jvm.internal.o.f(buttonB, "getDownloadContinueBtn(...)");
        List listI = ph5.c0.i(roundProgressBtnR, buttonB);
        if (listI.isEmpty()) {
            return;
        }
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            if (((View) it.next()).getVisibility() == 0) {
                return;
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new n(this));
        }
    }
}
