package nz4;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import nt0.kc;
import nt0.n8;

/* loaded from: classes13.dex */
public final class i0 extends ob3.a implements com.tencent.mm.modelbase.u0, oh3.q0 {

    /* renamed from: d, reason: collision with root package name */
    public i00.a f315681d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f315682e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f315683f;

    /* renamed from: g, reason: collision with root package name */
    public int f315684g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f315683f = oh5.h.a(new h0(this));
    }

    public static /* synthetic */ void S3(i0 i0Var, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        i0Var.R3(z16);
    }

    public final void I3() {
        i8 i8VarN3 = N3();
        if (i8VarN3 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FileDownLoadUIC", "msgInfo is null", null);
        } else {
            kotlinx.coroutines.l.d(us4.m.b(getActivity()), null, null, new z(i8VarN3, this, null), 3, null);
        }
    }

    public final com.tencent.mm.pluginsdk.model.app.d J3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        return ((g) d05.z.f207384a.a(activity).a(g.class)).I3();
    }

    public final jy4.e K3() {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            return (jy4.e) fVarD3.getState();
        }
        return null;
    }

    public final int L3(boolean z16) {
        StringBuilder sb6 = new StringBuilder("getFileSendStatus: isSend = ");
        sb6.append(z16);
        sb6.append(", stack = ");
        boolean z17 = x8.f182599a;
        sb6.append(new c4());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilePreviewUtil", sb6.toString(), null);
        return 101;
    }

    public final Long M3() {
        jy4.e eVarK3 = K3();
        if (eVarK3 != null) {
            return Long.valueOf(eVarK3.f284735g);
        }
        return null;
    }

    public final i8 N3() {
        MsgQuoteItem msgQuoteItem;
        Long lM3 = M3();
        jy4.e eVarK3 = K3();
        String str = eVarK3 != null ? eVarK3.f284736h : null;
        if (lM3 != null && str != null) {
            i8 i8VarN = sn0.g0.U0.n(str, lM3.longValue());
            if (i8VarN != null && i8VarN.getMsgId() != 0 && i8VarN.j() != null) {
                return i8VarN;
            }
            if (!(getIntent().getIntExtra("msg_type", 0) == 1) || (msgQuoteItem = (MsgQuoteItem) getIntent().getParcelableExtra("key_quoted_msg")) == null) {
                return null;
            }
            i8 i8Var = new i8();
            i8Var.setType(msgQuoteItem.f140681d);
            i8Var.v1(msgQuoteItem.f140682e);
            i8Var.G1(msgQuoteItem.f140683f);
            i8Var.r3(msgQuoteItem.f140686i);
            i8Var.g1(msgQuoteItem.f140687m);
            if (x8.D0(msgQuoteItem.f140684g, nt0.w1.s())) {
                i8Var.p1(1);
            }
            return i8Var;
        }
        return null;
    }

    public final hl.v O3() {
        return (hl.v) ((oh5.n) this.f315683f).getValue();
    }

    public final void P3() {
        String str;
        if (this.f315682e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "onDownLoadImpl hasTryOpen", null);
            return;
        }
        this.f315682e = true;
        jy4.e eVarK3 = K3();
        if (eVarK3 != null) {
            int i16 = eVarK3.f284744s;
            jy4.e eVarK32 = K3();
            if (eVarK32 == null || (str = eVarK32.f284748w) == null) {
                str = "";
            }
            if (i16 != 0) {
                if (i16 != 2) {
                    if (i16 == 74 || i16 == 6) {
                        V3(str, i16);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "onDownLoadImpl", null);
                        R3(false);
                    } else if (i16 != 7) {
                        Q3(0);
                        ft4.f fVarD3 = D3();
                        if (fVarD3 != null) {
                            fVarD3.v(new jy4.x());
                        }
                        AppCompatActivity activity = getActivity();
                        kotlin.jvm.internal.o.g(activity, "activity");
                        ((v) d05.z.f207384a.a(activity).a(v.class)).V3(8);
                    } else {
                        Intent intent = new Intent();
                        i8 i8VarN3 = N3();
                        intent.putExtra("App_MsgId", i8VarN3 != null ? Long.valueOf(i8VarN3.getMsgId()) : null);
                        intent.putExtra("App_MsgTalker", i8VarN3 != null ? i8VarN3.V0() : null);
                        BaseMvvmActivity baseMvvmActivityC3 = C3();
                        if (baseMvvmActivityC3 != null) {
                            baseMvvmActivityC3.setResult(-1, intent);
                            baseMvvmActivityC3.finish();
                        }
                    }
                } else if (!U3()) {
                    AppCompatActivity activity2 = getActivity();
                    kotlin.jvm.internal.o.g(activity2, "activity");
                    ((v) d05.z.f207384a.a(activity2).a(v.class)).Y3();
                }
            } else if (!V3(str, i16)) {
                AppCompatActivity activity3 = getActivity();
                kotlin.jvm.internal.o.g(activity3, "activity");
                d05.z zVar = d05.z.f207384a;
                ((v) zVar.a(activity3).a(v.class)).V3(8);
                O3().b().setVisibility(8);
                jy4.e eVarK33 = K3();
                String str2 = eVarK33 != null ? eVarK33.f284748w : null;
                ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).getClass();
                String strG = com.tencent.mm.pluginsdk.ui.tools.f.g(str2);
                kotlin.jvm.internal.o.f(strG, "getMimeTypeByExt(...)");
                if (yy0.t1.b(strG)) {
                    O3().g().setVisibility(8);
                    Q3(8);
                } else {
                    Q3(0);
                    ft4.f fVarD32 = D3();
                    if (fVarD32 != null) {
                        fVarD32.v(new jy4.x());
                    }
                }
                AppCompatActivity activity4 = getActivity();
                kotlin.jvm.internal.o.g(activity4, "activity");
                ((v) zVar.a(activity4).a(v.class)).X3();
            }
            ft4.f fVarD33 = D3();
            if (fVarD33 != null) {
                fVarD33.v(new jy4.r());
            }
        }
    }

    public final void Q3(int i16) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((v) d05.z.f207384a.a(activity).a(v.class)).U3(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R3(boolean r20) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nz4.i0.R3(boolean):void");
    }

    public final boolean T3() {
        z2 z2VarO;
        com.tencent.mm.pluginsdk.model.app.d dVarJ3 = J3();
        Long lM3 = M3();
        jy4.e eVarK3 = K3();
        String str = eVarK3 != null ? eVarK3.f284736h : null;
        i8 i8VarN3 = N3();
        i8 i8VarN32 = N3();
        String strJ = i8VarN32 != null ? i8VarN32.j() : null;
        jy4.e eVarK32 = K3();
        rn0.q qVar = eVarK32 != null ? eVarK32.f284738m : null;
        boolean z16 = false;
        if (lM3 == null || i8VarN3 == null || str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FileDownLoadUIC", "tryInitAttachInfo msgId is null or msgInfo is null or talker is null", null);
            return false;
        }
        boolean zB = true;
        if (dVarJ3 == null) {
            com.tencent.mm.pluginsdk.model.app.t0.s(lM3.longValue(), str, strJ, null);
            dVarJ3 = J3();
            if (dVarJ3 != null) {
                Object[] objArr = new Object[8];
                objArr[0] = Long.valueOf(dVarJ3.systemRowid);
                objArr[1] = Long.valueOf(dVarJ3.field_totalLen);
                objArr[2] = dVarJ3.field_fileFullPath;
                objArr[3] = Long.valueOf(dVarJ3.field_type);
                objArr[4] = dVarJ3.field_mediaId;
                objArr[5] = Long.valueOf(dVarJ3.field_msgInfoId);
                objArr[6] = Boolean.valueOf(dVarJ3.field_isUpload);
                String str2 = dVarJ3.field_signature;
                objArr[7] = Integer.valueOf(str2 == null ? -1 : str2.length());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "summerapp tryInitAttachInfo newInfo systemRowid [%d], totalLen[%d], field_fileFullPath[%s], type[%d], mediaId[%s], msgid[%d], upload[%b], signature len[%d]", objArr);
                if (!(qVar != null && qVar.f347479t == 0) || qVar.f347447l > 26214400) {
                    zB = true ^ yy0.t1.b(dVarJ3.field_signature);
                }
            }
        } else {
            z7 z7VarA = z7.a(dVarJ3.field_fileFullPath);
            String str3 = z7VarA.f199965f;
            if (str3 != null) {
                String strK = e8.k(str3, false, false);
                if (!str3.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            if (dVarJ3.field_status == 199) {
                z2VarO = a3.f199467a.o(z7VarA, null);
                if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "summerapp tryInitAttachInfo info exist but file not!", null);
                    com.tencent.mm.pluginsdk.model.app.t0.s(lM3.longValue(), str, strJ, null);
                }
            } else {
                z2VarO = null;
            }
            Object[] objArr2 = new Object[10];
            objArr2[0] = Long.valueOf(dVarJ3.systemRowid);
            objArr2[1] = Long.valueOf(dVarJ3.field_totalLen);
            objArr2[2] = dVarJ3.field_fileFullPath;
            objArr2[3] = Long.valueOf(dVarJ3.field_type);
            objArr2[4] = dVarJ3.field_mediaId;
            objArr2[5] = Long.valueOf(dVarJ3.field_msgInfoId);
            objArr2[6] = Boolean.valueOf(dVarJ3.field_isUpload);
            z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
            objArr2[7] = Boolean.valueOf(!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b));
            objArr2[8] = Long.valueOf(dVarJ3.field_status);
            String str4 = dVarJ3.field_signature;
            objArr2[9] = Integer.valueOf(str4 == null ? -1 : str4.length());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "summerapp tryInitAttachInfo info exist systemRowid [%d], totalLen[%d], field_fileFullPath[%s], type[%d], mediaId[%s], msgid[%d], upload[%b], file.exists[%b], status[%d], signature len[%d]", objArr2);
        }
        if (qVar == null) {
            z16 = zB;
        } else {
            if (dVarJ3 != null && ((int) dVarJ3.field_status) == 102) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "tryInitAttachInfo file is pause!", null);
            } else if (qVar.f347479t == 0 && qVar.f347447l <= 26214400) {
            }
            z16 = zB;
        }
        if (!z16) {
            com.tencent.mm.modelbase.s1 s1VarE = n8.e();
            jy4.e eVarK33 = K3();
            String str5 = eVarK33 != null ? eVarK33.C : null;
            jy4.e eVarK34 = K3();
            String str6 = eVarK34 != null ? eVarK34.f284750y : null;
            jy4.e eVarK35 = K3();
            String str7 = eVarK35 != null ? eVarK35.f284747v : null;
            jy4.e eVarK36 = K3();
            String str8 = eVarK36 != null ? eVarK36.f284748w : null;
            jy4.e eVarK37 = K3();
            s1VarE.g(new oh3.i0(dVarJ3, str5, str6, str7, str8, eVarK37 != null ? eVarK37.f284751z : null));
        }
        if (dVarJ3 != null) {
            jy4.e eVarK38 = K3();
            if (eVarK38 != null) {
                String field_fileFullPath = dVarJ3.field_fileFullPath;
                kotlin.jvm.internal.o.f(field_fileFullPath, "field_fileFullPath");
                eVarK38.E = field_fileFullPath;
            }
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((l0) d05.z.f207384a.a(activity).a(l0.class)).K3();
        }
        return z16;
    }

    public final boolean U3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        if (((v) d05.z.f207384a.a(activity).a(v.class)).O3()) {
            return false;
        }
        ft4.f fVarD3 = D3();
        if (fVarD3 == null) {
            return true;
        }
        fVarD3.v(new jy4.r());
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean V3(java.lang.String r5, int r6) {
        /*
            r4 = this;
            boolean r0 = r4.U3()
            r1 = 1
            if (r0 == 0) goto L8
            return r1
        L8:
            r0 = 0
            if (r5 != 0) goto Ld
            r5 = r0
            goto L11
        Ld:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.G0(r5)
        L11:
            if (r5 == 0) goto L61
            java.lang.Class<nz4.v> r5 = nz4.v.class
            java.lang.String r2 = "activity"
            if (r6 == 0) goto L3b
            r3 = 2
            if (r6 == r3) goto L24
            r3 = 6
            if (r6 == r3) goto L3b
            r3 = 74
            if (r6 == r3) goto L3b
            goto L51
        L24:
            androidx.appcompat.app.AppCompatActivity r6 = r4.getActivity()
            kotlin.jvm.internal.o.g(r6, r2)
            d05.z r2 = d05.z.f207384a
            d05.v r6 = r2.a(r6)
            androidx.lifecycle.c1 r5 = r6.a(r5)
            nz4.v r5 = (nz4.v) r5
            r5.Y3()
            goto L51
        L3b:
            androidx.appcompat.app.AppCompatActivity r6 = r4.getActivity()
            kotlin.jvm.internal.o.g(r6, r2)
            d05.z r2 = d05.z.f207384a
            d05.v r6 = r2.a(r6)
            androidx.lifecycle.c1 r5 = r6.a(r5)
            nz4.v r5 = (nz4.v) r5
            r5.W3()
        L51:
            ft4.f r5 = r4.D3()
            if (r5 == 0) goto L5f
            jy4.r r6 = new jy4.r
            r6.<init>()
            r5.v(r6)
        L5f:
            r5 = r1
            goto L62
        L61:
            r5 = r0
        L62:
            if (r5 == 0) goto L65
            return r1
        L65:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nz4.i0.V3(java.lang.String, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W3(int r20) {
        /*
            Method dump skipped, instructions count: 693
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nz4.i0.W3(int):void");
    }

    @Override // oh3.q0
    public void d0(oh3.l0 l0Var) {
        ah0.v.V(new g0(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new f0(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        i8 i8VarN3 = N3();
        if (i8VarN3 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FileDownLoadUIC", "removeDownloadCallback msgInfo is null", null);
            return;
        }
        String strV0 = i8VarN3.V0();
        kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
        h00.f fVar = new h00.f(strV0, i8VarN3.P0());
        fVar.f257211c = this.f315681d;
        fVar.f257214f = h00.b.f257190f;
        ((d00.e) ((e00.i) bv4.n0.c(e00.i.class))).Ka(fVar);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        n8.e().s(728, this);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        n8.e().a(728, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "summerapp onSceneEnd type[%d], [%d, %d, %s]", Integer.valueOf(scene.getType()), Integer.valueOf(i16), Integer.valueOf(i17), str);
        if ((scene.getType() == 221 || scene.getType() == 728) && scene.getType() == 728 && i16 == 0 && i17 == 0) {
            com.tencent.mm.pluginsdk.model.app.d dVarJ3 = J3();
            if (dVarJ3 == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "summerapp onSceneEnd getAppAttachInfo is null", null);
            } else {
                Object[] objArr = new Object[1];
                String str2 = dVarJ3.field_signature;
                objArr[0] = Integer.valueOf(str2 == null ? -1 : str2.length());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "summerapp onSceneEnd CheckBigFileDownload ok signature len[%d] start NetSceneDownloadAppAttach", objArr);
            }
            if (dVarJ3 != null) {
                L3(false);
                dVarJ3.field_status = 101;
                dVarJ3.field_lastModifyTime = kc.e();
                l5.aa().update(dVarJ3, new String[0]);
                I3();
            }
        }
    }
}
