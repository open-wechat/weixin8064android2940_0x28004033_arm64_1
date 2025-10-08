package com.tencent.mm.plugin.mv.ui;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import b32.h;
import b32.s1;
import bb3.b1;
import bb3.v0;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.p7;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.mv.ui.uic.x6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.tools.p0;
import com.tencent.mm.vfs.w6;
import d05.z;
import da3.z0;
import h90.h1;
import hp3.g;
import i90.x0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import np2.c;
import oh5.f0;
import ph5.o1;
import ph5.q1;
import pp2.f5;
import qo4.r1;
import tw4.a;
import wq4.lh4;
import wu0.f;

@a(33)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/MusicMvPostUI;", "Lcom/tencent/mm/plugin/mv/ui/BaseMusicMvUI;", "<init>", "()V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MusicMvPostUI extends BaseMusicMvUI {

    /* renamed from: o */
    public static final /* synthetic */ int f142067o = 0;

    /* renamed from: f */
    public lh4 f142068f;

    /* renamed from: g */
    public s1 f142069g;

    /* renamed from: h */
    public String f142070h;

    /* renamed from: i */
    public String f142071i;

    /* renamed from: m */
    public boolean f142072m;

    /* renamed from: n */
    public boolean f142073n;

    public final void L6(String str) {
        Intent intent = new Intent();
        intent.putExtra("CropImageMode", 1);
        j9 j9Var = j9.f96800a;
        StringBuilder sb6 = new StringBuilder("music_mv_cover_");
        lh4 lh4Var = this.f142068f;
        sb6.append(lh4Var != null ? Long.valueOf(lh4Var.getLong(4)) : null);
        sb6.append('_');
        char[] cArr = z2.f182641a;
        sb6.append(z2.b(str.getBytes()));
        intent.putExtra("CropImage_OutputPath", j9Var.f(sb6.toString()));
        intent.putExtra("CropImage_ImgPath", str);
        intent.putExtra("CropImage_from_scene", 4);
        this.f142072m = true;
        ((h1) ((x0) n0.c(x0.class))).getClass();
        r1 r1VarB = g.b();
        o.f(r1VarB, "uiCallback(...)");
        ((p7) r1VarB).m(this, intent, 1003);
    }

    public final void M6(boolean z16) throws ClassNotFoundException {
        f0 f0Var;
        lh4 lh4Var;
        v0 v0Var = new v0(this);
        N6();
        if (this.f142069g == null || (lh4Var = this.f142068f) == null) {
            f0Var = null;
        } else {
            bb3.h1.f14026a.b(lh4Var);
            v0Var.invoke(lh4Var);
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            m2.j("MicroMsg.Mv.MusicMvPostUI", "create finder contact", null);
            if (z16) {
                m mVarC = n0.c(f5.class);
                o.f(mVarC, "getService(...)");
                if (f5.ca((f5) mVarC, this, null, null, null, 12, null)) {
                    Intent intent = new Intent();
                    intent.setClassName(this, "com.tencent.mm.plugin.finder.ui.FinderCreateContactUI");
                    intent.putExtra("key_create_scene", 7);
                    intent.putExtra("key_router_to_profile", false);
                    intent.putExtra("key_mv_status", 2);
                    startActivityForResult(intent, 1002);
                }
            }
        }
    }

    public final void N6() {
        if (this.f142069g == null) {
            AppCompatActivity context = getContext();
            o.f(context, "getContext(...)");
            if (c.e(context).length() > 0) {
                b32.g gVar = h.f11556a;
                AppCompatActivity context2 = getContext();
                o.f(context2, "getContext(...)");
                this.f142069g = gVar.b(c.e(context2));
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c57;
    }

    @Override // com.tencent.mm.plugin.mv.ui.BaseMusicMvUI, com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return q1.g(setImportUIComponents, o1.a(x6.class));
        }
        return null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws ClassNotFoundException {
        switch (i16) {
            case 1000:
                if (i17 == -1 && intent != null) {
                    String stringExtra = intent.getStringExtra("KEY_RECORD_PHOTO_PATH");
                    if (stringExtra != null) {
                        this.f142071i = stringExtra;
                        L6(stringExtra);
                        break;
                    } else {
                        m2.s("MicroMsg.Mv.MusicMvPostUI", "capture null: ", null);
                        break;
                    }
                }
                break;
            case 1001:
                if (intent != null && i17 == -1) {
                    String strB = p0.b(getContext(), intent, py2.a.a());
                    if (strB != null) {
                        L6(strB);
                        break;
                    } else {
                        m2.j("MicroMsg.Mv.MusicMvPostUI", "onActivityResult: choose path null", null);
                        break;
                    }
                }
                break;
            case 1002:
                m2.j("MicroMsg.Mv.MusicMvPostUI", "callback create finder contact post", null);
                M6(false);
                break;
            case 1003:
                if (intent != null) {
                    String stringExtra2 = intent.getStringExtra("CropImage_OutputPath");
                    if (stringExtra2 != null) {
                        w6.h(this.f142071i);
                        if (i17 != -1) {
                            w6.h(stringExtra2);
                            break;
                        } else {
                            w6.h(this.f142070h);
                            this.f142070h = stringExtra2;
                            lh4 lh4Var = this.f142068f;
                            if (lh4Var != null) {
                                lh4Var.set(2, stringExtra2);
                            }
                            View viewFindViewById = findViewById(R.id.asz);
                            ImageView imageView = (ImageView) findViewById(R.id.o70);
                            if (imageView != null) {
                                f fVar = new f();
                                fVar.f417280a = true;
                                fVar.f417288i = 1;
                                vu0.a.b().i(stringExtra2, imageView, fVar.a(), new b1(this, viewFindViewById));
                                break;
                            }
                        }
                    } else {
                        m2.j("MicroMsg.Mv.MusicMvPostUI", "onActivityResult: crop path null", null);
                        break;
                    }
                }
                break;
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ((x6) z.f207384a.a(this).a(x6.class)).B3(this.f142068f, true, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0090  */
    @Override // com.tencent.mm.plugin.mv.ui.BaseMusicMvUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.MusicMvPostUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        z0.a(z0.f209553a, false, 1, null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f142072m) {
            this.f142072m = false;
        }
    }
}
