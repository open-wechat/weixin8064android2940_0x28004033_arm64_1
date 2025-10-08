package com.tencent.mm.plugin.finder.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.au0;
import wq4.ic2;
import wq4.ns0;
import wq4.ta2;
import wq4.tz4;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderSettingDetailInfoUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "Lpp2/xa;", "Lwq4/ta2;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class FinderSettingDetailInfoUI extends MMPreference implements pp2.xa {

    /* renamed from: e */
    public final String f121069e = "Finder.FinderSettingDetailInfoUI";

    /* renamed from: f */
    public final int f121070f = 1000;

    /* renamed from: g */
    public final int f121071g = 1001;

    /* renamed from: h */
    public final int f121072h = 1002;

    /* renamed from: i */
    public final int f121073i = 1003;

    /* renamed from: m */
    public String f121074m = "";

    /* renamed from: n */
    public b32.s1 f121075n;

    /* renamed from: o */
    public ic2 f121076o;

    /* renamed from: p */
    public ProgressDialog f121077p;

    /* renamed from: q */
    public pc f121078q;

    /* renamed from: r */
    public boolean f121079r;

    /* renamed from: s */
    public boolean f121080s;

    public static final void N6(FinderSettingDetailInfoUI finderSettingDetailInfoUI) {
        Intent intent = new Intent();
        intent.putExtra("key_scene", 1);
        intent.putExtra("finder_username", finderSettingDetailInfoUI.f121074m);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Vf(finderSettingDetailInfoUI, intent);
    }

    public static final void O6(FinderSettingDetailInfoUI finderSettingDetailInfoUI, int i16) {
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(finderSettingDetailInfoUI);
        r1Var.g(finderSettingDetailInfoUI.getString(i16));
        r1Var.a(true);
        r1Var.n(finderSettingDetailInfoUI.getString(R.string.chv));
        r1Var.o();
    }

    public final void M6() {
        if (this.f121080s) {
            return;
        }
        kotlinx.coroutines.l.d(getLifecycleAsyncScope(), null, null, new ff(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P6() {
        /*
            Method dump skipped, instructions count: 973
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderSettingDetailInfoUI.P6():void");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.al;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        ta2 req = (ta2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        ProgressDialog progressDialog = this.f121077p;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        if (ret.getInteger(1) == 0) {
            tw4.u7.makeText(this, getString(R.string.f9d), 0).show();
            Intent intent = new Intent();
            intent.putExtra("NEED_REFRESH_AVATAR", true);
            setResult(-1, intent);
        } else {
            tw4.u7.makeText(this, getString(R.string.f9b), 0).show();
        }
        if (this.f121080s || ret.getInteger(1) == 0) {
            this.f121080s = false;
            M6();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [oh5.f0] */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        Object obj;
        Object obj2;
        Object obj3;
        String str;
        int i18;
        super.onActivityResult(i16, i17, intent);
        int i19 = this.f121070f;
        int i26 = this.f121071g;
        String str2 = this.f121069e;
        if (i16 == i19) {
            if (intent == null || i17 != -1) {
                return;
            }
            setIntent(new Intent());
            String strB = com.tencent.mm.ui.tools.p0.b(getContext(), intent, py2.a.a());
            if (com.tencent.mm.sdk.platformtools.x8.K0(strB) || !com.tencent.mm.vfs.w6.k(strB)) {
                com.tencent.mm.sdk.platformtools.m2.s(str2, "no img select", null);
                return;
            }
            getIntent().putExtra("key_source_img_path", strB);
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Intent intent2 = getIntent();
            j0Var.getClass();
            ((w00.e) bv4.n0.c(w00.e.class)).getClass();
            rj2.t.f346601a.a(this, intent2, i26);
            return;
        }
        if (i16 == i26) {
            if (intent == null || i17 != -1) {
                return;
            }
            String stringExtra = intent.getStringExtra("key_result_img_path");
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) || !com.tencent.mm.vfs.w6.k(stringExtra)) {
                com.tencent.mm.sdk.platformtools.m2.s(str2, "no avatar set", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str2, "avatar file length %d KB", Long.valueOf(com.tencent.mm.vfs.w6.l(stringExtra) / 1024));
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            k32.q0 q0Var = k32.q0.f286042e;
            kotlin.jvm.internal.o.d(stringExtra);
            String str3 = this.f121074m;
            q0Var.getClass();
            dm.l lVar = new dm.l();
            lVar.f214947d = "task_NetSceneUploadHead";
            StringBuilder sb6 = new StringBuilder("finder_headimg_upload_");
            char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
            sb6.append(com.tencent.mm.sdk.platformtools.z2.b(stringExtra.getBytes()));
            lVar.field_mediaId = sb6.toString();
            lVar.field_priority = 2;
            lVar.field_needStorage = true;
            lVar.field_fullpath = stringExtra;
            lVar.field_fileType = 20301;
            lVar.field_appType = 222;
            lVar.field_force_aeskeycdn = false;
            lVar.field_trysafecdn = true;
            lVar.field_enable_hitcheck = false;
            lVar.field_talker = "";
            lVar.field_isStreamMedia = false;
            lVar.field_bzScene = 2;
            k32.l0 l0Var = new k32.l0(str3, this, stringExtra);
            String str4 = "start cdn upload task taskName:" + lVar.f214947d + " pullpath:" + lVar.field_fullpath;
            String str5 = k32.q0.f286043f;
            com.tencent.mm.sdk.platformtools.m2.j(str5, str4, null);
            if (((wv.f) ((xv.x) bv4.n0.c(xv.x.class))).sa(lVar, new WeakReference(l0Var)) == null) {
                com.tencent.mm.sdk.platformtools.m2.e(str5, "cdn addSendTask failed taskName:" + lVar.f214947d, null);
            }
            showProgress();
            return;
        }
        ?? r46 = oh5.f0.f319900a;
        if (i16 == this.f121072h) {
            if (intent == null || i17 != -1) {
                return;
            }
            String stringExtra2 = intent.getStringExtra("Country");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            String stringExtra3 = intent.getStringExtra("Contact_Province");
            String str6 = stringExtra3 == null ? "" : stringExtra3;
            String stringExtra4 = intent.getStringExtra("Contact_City");
            String str7 = stringExtra4 == null ? "" : stringExtra4;
            com.tencent.mm.sdk.platformtools.m2.j(str2, "countryCode " + stringExtra2 + " provinceCode" + str6 + " cityCode" + str7, null);
            if (kotlin.jvm.internal.o.b(stringExtra2, "unshow")) {
                k12.b bVar = k12.b.f285577e;
                b32.s1 s1Var = this.f121075n;
                String str8 = s1Var != null ? s1Var.field_username : null;
                if (str8 == null) {
                    str8 = "";
                }
                q12.b bVarT = k12.a.T(bVar, str8, false, 2, null);
                int i27 = (bVarT != null ? bVarT.field_extFlag : 0) & (-5);
                b32.s1 s1Var2 = this.f121075n;
                String str9 = s1Var2 != null ? s1Var2.field_username : null;
                if (str9 == null) {
                    str9 = "";
                }
                q12.c cVar = new q12.c(str9);
                cVar.field_extFlag = i27;
                q12.j jVar = q12.j.f332234p;
                bVar.P2(cVar, jVar);
                b32.s1 s1Var3 = this.f121075n;
                String str10 = s1Var3 != null ? s1Var3.field_username : null;
                if (str10 == null) {
                    str10 = "";
                }
                q12.c cVar2 = new q12.c(str10);
                cVar2.field_extFlag = i27;
                bVar.P2(cVar2, jVar);
                i18 = 1;
                str = "";
            } else {
                str = stringExtra2;
                i18 = 0;
            }
            b32.s1 s1Var4 = this.f121075n;
            if (s1Var4 != null) {
                au0 au0Var = s1Var4.field_extInfo;
                if (au0Var != null) {
                    au0Var.set(0, str);
                    au0Var.set(1, str6);
                    au0Var.set(2, str7);
                    str = r46;
                }
                if (str == null) {
                    au0 au0Var2 = new au0();
                    s1Var4.field_extInfo = au0Var2;
                    au0Var2.set(0, str);
                    s1Var4.field_extInfo.set(1, str6);
                    s1Var4.field_extInfo.set(2, str7);
                }
                b32.h.f11556a.o(s1Var4);
                this.f121080s = true;
            }
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            k32.q0.f286042e.v(str, str6, str7, i18, this, this.f121074m);
            ah0.v.V(gf.f121614d);
            showProgress();
            return;
        }
        if (i16 != this.f121073i) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "handleActivityResult by selectProfileCoverHelper: " + i16 + ' ' + i17, null);
            pc pcVar = this.f121078q;
            if (pcVar != null) {
                MMActivity mMActivity = pcVar.f121919a;
                switch (i16) {
                    case 2000:
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelectCoverHelper", "REQUEST_CODE_CAPTURE_PROFILE_COVER return", null);
                        break;
                    case 2001:
                        if (intent != null && i17 == -1) {
                            String strB2 = com.tencent.mm.ui.tools.p0.b(mMActivity, intent, py2.a.a());
                            kotlin.jvm.internal.o.d(strB2);
                            pcVar.c(strB2);
                            break;
                        }
                        break;
                    case 2002:
                        if (intent != null && i17 == -1) {
                            String stringExtra5 = intent.getStringExtra("key_result_img_path");
                            pcVar.d();
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra5) && com.tencent.mm.vfs.w6.k(stringExtra5)) {
                                String str11 = stringExtra5 != null ? stringExtra5 : "";
                                hc hcVar = new hc(pcVar, stringExtra5);
                                sf2.w5 w5Var = pcVar.f121921c;
                                w5Var.getClass();
                                d05.e.launch$default(w5Var, null, null, new sf2.r5(str11, w5Var, hcVar, null), 3, null);
                                break;
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.s("Finder.SelectCoverHelper", "no profile cover set", null);
                                qp2.f fVar = pcVar.f121920b;
                                if (fVar != null) {
                                    fVar.b();
                                }
                                tw4.u7.g(mMActivity, pcVar.b(R.string.f9c));
                                break;
                            }
                        }
                        break;
                    case 2003:
                        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                        Context applicationContext = mMActivity.getApplicationContext();
                        String strA = py2.a.a();
                        ((i70.e) oVar).getClass();
                        String strB3 = com.tencent.mm.pluginsdk.ui.tools.g7.b(applicationContext, intent, strA);
                        if (strB3 != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.SelectCoverHelper", "REQUEST_CODE_CAPTURE_PROFILE_COVER_OLD: path:".concat(strB3), null);
                            pcVar.c(strB3);
                            break;
                        }
                        break;
                }
                return;
            }
            return;
        }
        if (intent == null || i17 != -1) {
            return;
        }
        String stringExtra6 = intent.getStringExtra("key_output_sex");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        if (stringExtra6.length() > 0) {
            k12.b bVar2 = k12.b.f285577e;
            b32.s1 s1Var5 = this.f121075n;
            String str12 = s1Var5 != null ? s1Var5.field_username : null;
            if (str12 == null) {
                str12 = "";
            }
            q12.b bVarT2 = k12.a.T(bVar2, str12, false, 2, null);
            int i28 = bVarT2 != null ? bVarT2.field_extFlag : 0;
            b32.s1 s1Var6 = this.f121075n;
            if (s1Var6 != null) {
                int iHashCode = stringExtra6.hashCode();
                if (iHashCode != -1278174388) {
                    if (iHashCode != -840239850) {
                        if (iHashCode != 3343885 || !stringExtra6.equals("male")) {
                            return;
                        }
                        au0 au0Var3 = s1Var6.field_extInfo;
                        if (au0Var3 != null) {
                            au0Var3.set(3, 1);
                            obj3 = r46;
                        } else {
                            obj3 = null;
                        }
                        if (obj3 == null) {
                            au0 au0Var4 = new au0();
                            s1Var6.field_extInfo = au0Var4;
                            au0Var4.set(3, 1);
                        }
                        b32.h.f11556a.o(s1Var6);
                        int i29 = i28 | 8;
                        b32.s1 s1Var7 = this.f121075n;
                        str = s1Var7 != null ? s1Var7.field_username : null;
                        q12.c cVar3 = new q12.c(str != null ? str : "");
                        cVar3.field_extFlag = i29;
                        bVar2.P2(cVar3, q12.j.f332234p);
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        k32.q0 q0Var2 = k32.q0.f286042e;
                        au0 au0Var5 = s1Var6.field_extInfo;
                        q0Var2.x(au0Var5 != null ? au0Var5.getInteger(3) : 0, 0, this, this.f121074m);
                    } else {
                        if (!stringExtra6.equals("unshow")) {
                            return;
                        }
                        au0 au0Var6 = s1Var6.field_extInfo;
                        if (au0Var6 != null) {
                            au0Var6.set(3, 0);
                            obj2 = r46;
                        } else {
                            obj2 = null;
                        }
                        if (obj2 == null) {
                            au0 au0Var7 = new au0();
                            s1Var6.field_extInfo = au0Var7;
                            au0Var7.set(3, 0);
                        }
                        b32.h.f11556a.o(s1Var6);
                        int i36 = i28 & (-9);
                        b32.s1 s1Var8 = this.f121075n;
                        str = s1Var8 != null ? s1Var8.field_username : null;
                        q12.c cVar4 = new q12.c(str != null ? str : "");
                        cVar4.field_extFlag = i36;
                        bVar2.P2(cVar4, q12.j.f332234p);
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        k32.q0 q0Var3 = k32.q0.f286042e;
                        au0 au0Var8 = s1Var6.field_extInfo;
                        q0Var3.x(au0Var8 != null ? au0Var8.getInteger(3) : 0, 1, this, this.f121074m);
                    }
                } else {
                    if (!stringExtra6.equals("female")) {
                        return;
                    }
                    au0 au0Var9 = s1Var6.field_extInfo;
                    if (au0Var9 != null) {
                        au0Var9.set(3, 2);
                        obj = r46;
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        au0 au0Var10 = new au0();
                        s1Var6.field_extInfo = au0Var10;
                        au0Var10.set(3, 2);
                    }
                    b32.h.f11556a.o(s1Var6);
                    int i37 = i28 | 8;
                    b32.s1 s1Var9 = this.f121075n;
                    str = s1Var9 != null ? s1Var9.field_username : null;
                    q12.c cVar5 = new q12.c(str != null ? str : "");
                    cVar5.field_extFlag = i37;
                    bVar2.P2(cVar5, q12.j.f332234p);
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    k32.q0 q0Var4 = k32.q0.f286042e;
                    au0 au0Var11 = s1Var6.field_extInfo;
                    q0Var4.x(au0Var11 != null ? au0Var11.getInteger(3) : 0, 0, this, this.f121074m);
                }
                this.f121080s = true;
                ah0.v.V(hf.f121645d);
            }
            showProgress();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("finder_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f121074m = stringExtra;
        if (stringExtra.length() == 0) {
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f121074m = np2.c.e(context);
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f121069e, "myFinderUser " + this.f121074m, null);
        setMMTitle(R.string.f4a);
        this.f121078q = new pc(this, this.f121074m);
        setBackBtn(new Cif(this));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        pc pcVar = this.f121078q;
        if (pcVar != null) {
            pcVar.f121921c.onCleared();
        }
        this.f121078q = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0189  */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r r13, com.tencent.mm.ui.base.preference.Preference r14) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 736
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderSettingDetailInfoUI.onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r, com.tencent.mm.ui.base.preference.Preference):boolean");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeLongClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference, View view) {
        LinkedList list;
        String string;
        kotlin.jvm.internal.o.d(preference);
        String str = preference.f186190q;
        Object obj = null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f121069e, "long click " + str, null);
        if (!kotlin.jvm.internal.o.b(str, "settings_finder_id")) {
            return super.onPreferenceTreeLongClick(rVar, preference, view);
        }
        ic2 ic2Var = this.f121076o;
        if (ic2Var != null && (list = ic2Var.getList(20)) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                FinderContact finderContact = (FinderContact) ((tz4) next).getCustom(1);
                if (kotlin.jvm.internal.o.b(finderContact != null ? finderContact.getUsername() : null, this.f121074m)) {
                    obj = next;
                    break;
                }
            }
            tz4 tz4Var = (tz4) obj;
            if (tz4Var != null && (string = tz4Var.getString(41)) != null) {
                com.tencent.mm.sdk.platformtools.b0.e(string);
                tw4.u7.m(getContext(), getContext().getResources().getString(R.string.ewg));
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        M6();
        P6();
    }

    public final void showProgress() {
        ProgressDialog progressDialog = this.f121077p;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        this.f121077p = tw4.e1.P(this, "", getString(R.string.yb), true, false, null);
    }
}
