package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;

@tw4.a(32)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u000b\u0010\fR$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusDetailActivity;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/modelbase/u0;", "Landroid/view/View;", "g", "Landroid/view/View;", "getIvMask", "()Landroid/view/View;", "setIvMask", "(Landroid/view/View;)V", "ivMask", "<init>", "()V", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes10.dex */
public final class TextStatusDetailActivity extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f163563r = 0;

    /* renamed from: e, reason: collision with root package name */
    public b64.f f163564e;

    /* renamed from: f, reason: collision with root package name */
    public r54.h1 f163565f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public View ivMask;

    /* renamed from: h, reason: collision with root package name */
    public FrameLayout f163567h;

    /* renamed from: i, reason: collision with root package name */
    public MMTPEffectVideoLayout f163568i;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f163569m;

    /* renamed from: n, reason: collision with root package name */
    public FrameLayout f163570n;

    /* renamed from: o, reason: collision with root package name */
    public e64.o0 f163571o;

    /* renamed from: p, reason: collision with root package name */
    public y45.r f163572p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f163573q;

    public final void K6() {
        y64.b player;
        y64.b player2;
        FrameLayout frameLayout = this.f163567h;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        FrameLayout frameLayout2 = this.f163567h;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.f163568i;
        if (mMTPEffectVideoLayout != null && (player2 = mMTPEffectVideoLayout.getPlayer()) != null) {
            ((y64.v) player2).P();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout2 = this.f163568i;
        if (mMTPEffectVideoLayout2 != null && (player = mMTPEffectVideoLayout2.getPlayer()) != null) {
            player.recycle();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout3 = this.f163568i;
        if (mMTPEffectVideoLayout3 != null) {
            mMTPEffectVideoLayout3.g();
        }
    }

    public final b64.f L6() {
        b64.f fVar = this.f163564e;
        if (fVar != null) {
            return fVar;
        }
        kotlin.jvm.internal.o.o("info");
        throw null;
    }

    public final r54.h1 M6() {
        r54.h1 h1Var = this.f163565f;
        if (h1Var != null) {
            return h1Var;
        }
        kotlin.jvm.internal.o.o("loadLogic");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N6(b64.f r9) {
        /*
            r8 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            if (r9 == 0) goto La
            e64.o0 r9 = ja0.i0.x(r9, r2, r0, r1)
            goto Lb
        La:
            r9 = r1
        Lb:
            if (r9 == 0) goto L9e
            java.lang.String r3 = n54.a.d(r9)
            if (r3 == 0) goto L1c
            boolean r3 = wk5.n0.K(r3)
            if (r3 == 0) goto L1a
            goto L1c
        L1a:
            r3 = r2
            goto L1d
        L1c:
            r3 = r0
        L1d:
            if (r3 != 0) goto L9e
            y45.r r3 = r8.f163572p
            if (r3 != 0) goto L24
            goto L33
        L24:
            e64.o0 r3 = r8.f163571o
            if (r3 == 0) goto L30
            boolean r3 = com.tencent.mm.plugin.textstatus.ui.c.b(r3, r9)
            if (r3 != r0) goto L30
            r3 = r0
            goto L31
        L30:
            r3 = r2
        L31:
            if (r3 != 0) goto L34
        L33:
            r0 = r2
        L34:
            if (r0 != 0) goto L95
            y45.r r0 = r8.f163572p
            if (r0 == 0) goto L3d
            r0.h()
        L3d:
            y45.r r0 = r8.f163572p
            if (r0 == 0) goto L44
            r0.f()
        L44:
            y45.r r0 = r8.f163572p
            if (r0 == 0) goto L4b
            r0.onDestroy()
        L4b:
            r8.f163572p = r1
            r8.f163571o = r1
            android.widget.FrameLayout r0 = r8.f163570n
            if (r0 == 0) goto L56
            r0.removeAllViews()
        L56:
            java.lang.String r0 = n54.a.d(r9)
            if (r0 != 0) goto L5e
            java.lang.String r0 = ""
        L5e:
            java.util.LinkedList r3 = r9.f219266g
            e64.t r4 = new e64.t
            r4.<init>()
            r4.f219338d = r2
            r5 = 3
            r4.f219339e = r5
            b64.f r5 = r8.L6()
            int r5 = r5.field_CreateTime
            r4.f219341g = r5
            android.widget.FrameLayout r5 = r8.f163570n     // Catch: java.lang.Throwable -> L91
            if (r5 != 0) goto L77
            goto L91
        L77:
            if (r3 == 0) goto L7e
            e64.j0 r3 = h64.a1.a(r3)     // Catch: java.lang.Throwable -> L91
            goto L7f
        L7e:
            r3 = r1
        L7f:
            h64.z0 r6 = h64.z0.f259495a     // Catch: java.lang.Throwable -> L91
            if (r3 == 0) goto L86
            java.lang.String r7 = r3.f219189d     // Catch: java.lang.Throwable -> L91
            goto L87
        L86:
            r7 = r1
        L87:
            s44.r0 r6 = r6.a(r7)     // Catch: java.lang.Throwable -> L91
            if (r6 == 0) goto L91
            y45.r r1 = r6.Td(r0, r5, r3, r4)     // Catch: java.lang.Throwable -> L91
        L91:
            r8.f163572p = r1
            r8.f163571o = r9
        L95:
            android.widget.FrameLayout r9 = r8.f163570n
            if (r9 != 0) goto L9a
            goto Lc8
        L9a:
            r9.setVisibility(r2)
            goto Lc8
        L9e:
            y45.r r9 = r8.f163572p
            if (r9 == 0) goto La5
            r9.h()
        La5:
            y45.r r9 = r8.f163572p
            if (r9 == 0) goto Lac
            r9.f()
        Lac:
            y45.r r9 = r8.f163572p
            if (r9 == 0) goto Lb3
            r9.onDestroy()
        Lb3:
            r8.f163572p = r1
            r8.f163571o = r1
            android.widget.FrameLayout r9 = r8.f163570n
            if (r9 == 0) goto Lbe
            r9.removeAllViews()
        Lbe:
            android.widget.FrameLayout r9 = r8.f163570n
            if (r9 != 0) goto Lc3
            goto Lc8
        Lc3:
            r0 = 8
            r9.setVisibility(r0)
        Lc8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.TextStatusDetailActivity.N6(b64.f):void");
    }

    public final void O6() throws NoSuchAlgorithmException {
        String strG;
        String str = L6().field_UserName;
        b64.f fVarL6 = L6();
        if (fVarL6.field_MediaType != 2) {
            K6();
            return;
        }
        FrameLayout frameLayout = this.f163567h;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout = new MMTPEffectVideoLayout(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        FrameLayout frameLayout2 = this.f163567h;
        if (frameLayout2 != null) {
            frameLayout2.addView(mMTPEffectVideoLayout, layoutParams);
        }
        FrameLayout frameLayout3 = this.f163567h;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(0);
        }
        String str2 = fVarL6.field_MediaUrl;
        if (str2 != null) {
            byte[] bytes = str2.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            strG = rj.k.g(bytes);
        } else {
            strG = null;
        }
        String str3 = strG == null ? "" : strG;
        String field_MediaUrl = fVarL6.field_MediaUrl;
        String str4 = field_MediaUrl != null ? field_MediaUrl : null;
        String str5 = str4 == null ? "" : str4;
        p64.n nVar = p64.n.f325388a;
        kotlin.jvm.internal.o.f(field_MediaUrl, "field_MediaUrl");
        kotlin.jvm.internal.o.d(str);
        String strC = nVar.c(field_MediaUrl, str);
        int i16 = fVarL6.field_mediaWidth;
        int i17 = fVarL6.field_mediaHeight;
        if (i16 <= 0 || i17 <= 0) {
            pg pgVarA = qg.a(this);
            pg pgVarA2 = qg.a(this);
            i16 = pgVarA.f196354a;
            i17 = pgVarA2.f196355b;
        }
        r64.a aVar = new r64.a(str3, strC, str5, i16, i17);
        aVar.f342869e = false;
        mMTPEffectVideoLayout.setMediaInfo(aVar);
        y64.b player = mMTPEffectVideoLayout.getPlayer();
        if (player != null) {
            ((y64.v) player).f432468k = true;
        }
        y64.b player2 = mMTPEffectVideoLayout.getPlayer();
        if (player2 != null) {
            ((y64.v) player2).A(true);
        }
        mMTPEffectVideoLayout.getEffectManager().d();
        if (fVarL6.J0()) {
            ra5.b bVarB = mMTPEffectVideoLayout.getEffectManager().b();
            bVarB.d(5.0f);
            bVarB.e(1.0f);
        }
        this.f163568i = mMTPEffectVideoLayout;
        y64.b player3 = mMTPEffectVideoLayout.getPlayer();
        if (player3 != null) {
            ((y64.v) player3).O();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45552cz2;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0227  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.TextStatusDetailActivity.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        K6();
        M6().q();
        M6().p();
        y45.r rVar = this.f163572p;
        if (rVar != null) {
            rVar.h();
        }
        y45.r rVar2 = this.f163572p;
        if (rVar2 != null) {
            rVar2.f();
        }
        y45.r rVar3 = this.f163572p;
        if (rVar3 != null) {
            rVar3.onDestroy();
        }
        this.f163572p = null;
        this.f163571o = null;
        rg0.j1.d().s(5967, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        y64.b player;
        super.onPause();
        y45.r rVar = this.f163572p;
        if (rVar != null) {
            rVar.h();
        }
        y45.r rVar2 = this.f163572p;
        if (rVar2 != null) {
            rVar2.f();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.f163568i;
        if (mMTPEffectVideoLayout == null || (player = mMTPEffectVideoLayout.getPlayer()) == null) {
            return;
        }
        y64.b.h(player, false, false, 3, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        y64.b player;
        super.onResume();
        y45.r rVar = this.f163572p;
        if (rVar != null) {
            rVar.i();
        }
        y45.r rVar2 = this.f163572p;
        if (rVar2 != null) {
            rVar2.g();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.f163568i;
        if (mMTPEffectVideoLayout == null || (player = mMTPEffectVideoLayout.getPlayer()) == null) {
            return;
        }
        ((y64.v) player).O();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        boolean z16;
        if (n1Var instanceof t54.a) {
            com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
            ((t54.a) n1Var).getClass();
            s1VarD.s(5967, this);
            if (i16 == 0 && i17 == 0) {
                z16 = true;
            } else {
                AppCompatActivity context = getContext();
                if (context != null) {
                    tw4.e1.r(context, context.getString(R.string.f49110jv3), "");
                }
                z16 = false;
            }
            if (z16) {
                finish();
            }
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f163573q;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }

    public final void setIvMask(View view) {
        this.ivMask = view;
    }
}
