package com.tencent.mm.plugin.textstatus.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StatusCardFeedItemScrollEvent;
import com.tencent.mm.autogen.events.StatusExpandMiniCardEvent;
import com.tencent.mm.autogen.events.StatusSquareUpdateEvent;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;

@tw4.a(35)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusCardFeedsActivity;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "com/tencent/mm/plugin/textstatus/ui/l3", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class TextStatusCardFeedsActivity extends MMSecDataActivity {

    /* renamed from: p */
    public static final l3 f163539p = new l3(null);

    /* renamed from: q */
    public static final LinkedList f163540q = new LinkedList();

    /* renamed from: r */
    public static boolean f163541r;

    /* renamed from: s */
    public static final TextStatusCardFeedsActivity$Companion$updateListener$1 f163542s;

    /* renamed from: f */
    public boolean f163544f;

    /* renamed from: n */
    public x54.i f163549n;

    /* renamed from: e */
    public String f163543e = "SCENE_DEFAULT";

    /* renamed from: g */
    public final ArrayList f163545g = new ArrayList();

    /* renamed from: h */
    public final oh5.g f163546h = oh5.h.a(new z3(this));

    /* renamed from: i */
    public final oh5.g f163547i = oh5.h.a(new i4(this));

    /* renamed from: m */
    public final oh5.g f163548m = oh5.h.a(new l4(this));

    /* renamed from: o */
    public final m3 f163550o = new m3(this);

    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.textstatus.ui.TextStatusCardFeedsActivity$Companion$updateListener$1] */
    static {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f163542s = new IListener<StatusSquareUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.textstatus.ui.TextStatusCardFeedsActivity$Companion$updateListener$1
            {
                this.__eventId = -2021918734;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                StatusSquareUpdateEvent event = (StatusSquareUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                TextStatusCardFeedsActivity.f163541r = true;
                return true;
            }
        };
    }

    public ArrayList M6(Collection preDataItemList, String str) {
        kotlin.jvm.internal.o.g(preDataItemList, "preDataItemList");
        ArrayList arrayList = new ArrayList();
        Iterator it = preDataItemList.iterator();
        while (it.hasNext()) {
            arrayList.add(new y54.b(ph5.n0.T0((Collection) it.next())));
        }
        arrayList.add(new x54.a());
        return arrayList;
    }

    public final ImageView N6() {
        Object value = ((oh5.n) this.f163546h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    public Drawable O6() {
        Drawable drawableI = is4.a.i(getContext(), R.drawable.c5);
        kotlin.jvm.internal.o.f(drawableI, "getDrawable(...)");
        return drawableI;
    }

    public final WxRecyclerView P6() {
        Object value = ((oh5.n) this.f163547i).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WxRecyclerView) value;
    }

    public final void Q6() {
        ((TextStatusCardFeedUIC) component(TextStatusCardFeedUIC.class)).f163841r = false;
        TextStatusCardFeedUIC textStatusCardFeedUIC = (TextStatusCardFeedUIC) component(TextStatusCardFeedUIC.class);
        StatusCardFeedItemScrollEvent statusCardFeedItemScrollEvent = textStatusCardFeedUIC.B;
        if (statusCardFeedItemScrollEvent != null) {
            statusCardFeedItemScrollEvent.e();
        }
        textStatusCardFeedUIC.B = null;
        if (s44.r1.h()) {
            StatusExpandMiniCardEvent statusExpandMiniCardEvent = textStatusCardFeedUIC.C;
            if (statusExpandMiniCardEvent != null) {
                statusExpandMiniCardEvent.e();
            }
            textStatusCardFeedUIC.C = null;
        }
        View viewFindViewById = findViewById(R.id.hxz);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(getResources().getColor(R.color.x));
        }
    }

    public boolean R6() {
        return kotlin.jvm.internal.o.b(this.f163543e, "SCENE_DEFAULT");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        Intent intent = new Intent();
        intent.putExtra("KEY_SCROLL_USER_NAME", ((TextStatusCardFeedUIC) component(TextStatusCardFeedUIC.class)).f163833g);
        intent.putExtra("VALUE_EXIT_HAS_GO_EDIT", f163541r);
        setResult(-1, intent);
        StatusExpandMiniCardEvent statusExpandMiniCardEvent = new StatusExpandMiniCardEvent();
        statusExpandMiniCardEvent.f52204g.f214130a = ((TextStatusCardFeedUIC) d05.z.f207384a.a(this).a(TextStatusCardFeedUIC.class)).f163834h;
        statusExpandMiniCardEvent.e();
        if (((TextStatusCardFeedUIC) component(TextStatusCardFeedUIC.class)).F3()) {
            if (!(s44.r1.h() && kotlin.jvm.internal.o.b(this.f163543e, "SCENE_HISTORY_FEED"))) {
                Object value = ((oh5.n) this.f163548m).getValue();
                kotlin.jvm.internal.o.f(value, "getValue(...)");
                View view = (View) value;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusCardFeedsActivity", "finish", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/TextStatusCardFeedsActivity", "finish", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                String stringExtra = getIntent().getStringExtra("KEY_EXIT_CARD_ANIM_STYLE");
                if (kotlin.jvm.internal.o.b(stringExtra, "VALUE_EXIT_CARD_ANIM_AVATAR_STYLE")) {
                    n3 n3Var = new n3(this);
                    N6().setVisibility(0);
                    ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(N6(), getIntent().getStringExtra("KEY_USER_NAME"), 0.0f);
                    int intExtra = getIntent().getIntExtra("KEY_START_CARD_ANIM_X_OFFSET", -1);
                    int intExtra2 = getIntent().getIntExtra("KEY_START_CARD_ANIM_Y_OFFSET", -1);
                    if (intExtra == -1 || intExtra2 == -1) {
                        return;
                    }
                    View contentView = getContentView();
                    if (contentView != null) {
                        contentView.setClipToOutline(true);
                    }
                    contentView.setTranslationX(0.0f);
                    contentView.setTranslationY(0.0f);
                    N6().setAlpha(0.0f);
                    int iH = is4.a.h(this, R.dimen.db);
                    int iH2 = is4.a.h(this, R.dimen.db);
                    contentView.setPivotX(0.0f);
                    contentView.setPivotY(0.0f);
                    ViewPropertyAnimator viewPropertyAnimatorTranslationY = contentView.animate().translationX(intExtra).translationY(intExtra2);
                    viewPropertyAnimatorTranslationY.setDuration(200L);
                    viewPropertyAnimatorTranslationY.start();
                    viewPropertyAnimatorTranslationY.setUpdateListener(new u3(contentView, iH2, iH2, this, iH));
                    viewPropertyAnimatorTranslationY.setListener(new v3(n3Var));
                    return;
                }
                if (!kotlin.jvm.internal.o.b(stringExtra, "VALUE_EXIT_CARD_ANIM_CARD_STYLE")) {
                    super.finish();
                    overridePendingTransition(R.anim.p, R.anim.dd);
                    return;
                }
                o3 o3Var = new o3(this);
                int intExtra3 = getIntent().getIntExtra("KEY_START_CARD_ANIM_X_OFFSET", -1);
                int intExtra4 = getIntent().getIntExtra("KEY_START_CARD_ANIM_Y_OFFSET", -1);
                if (intExtra3 == -1 || intExtra4 == -1) {
                    return;
                }
                View contentView2 = getContentView();
                if (contentView2 != null) {
                    contentView2.setClipToOutline(true);
                }
                contentView2.setTranslationX(0.0f);
                contentView2.setTranslationY(0.0f);
                N6().setAlpha(0.0f);
                int iH3 = is4.a.h(this, R.dimen.dv);
                int iH4 = is4.a.h(this, R.dimen.cc);
                int iH5 = is4.a.h(this, R.dimen.ak4);
                contentView2.setPivotX(0.0f);
                contentView2.setPivotY(0.0f);
                ViewPropertyAnimator viewPropertyAnimatorTranslationY2 = contentView2.animate().translationX(intExtra3).translationY(intExtra4);
                viewPropertyAnimatorTranslationY2.setDuration(200L);
                viewPropertyAnimatorTranslationY2.start();
                viewPropertyAnimatorTranslationY2.setUpdateListener(new x3(contentView2, iH4, iH5, iH3));
                viewPropertyAnimatorTranslationY2.setListener(new y3(o3Var));
                return;
            }
        }
        super.finish();
        overridePendingTransition(R.anim.p, R.anim.dd);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public int getCustomBounceId() {
        return R.id.m8u;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cym;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        try {
            int i16 = ((TextStatusCardFeedUIC) component(TextStatusCardFeedUIC.class)).f163838o;
            cb cbVar = (cb) component(cb.class);
            ArrayList arrayList = new ArrayList();
            Iterator it = f163540q.iterator();
            while (it.hasNext()) {
                arrayList.add(new y54.b((LinkedList) it.next()));
            }
            arrayList.add(new x54.a());
            cbVar.f163853f = new WxRecyclerAdapter(new TextStatusCardFeedsActivity$buildItemConverts$1(this, this.f163543e, R6()), arrayList, false);
            P6().setAdapter(cbVar.f163853f);
            WxRecyclerView wxRecyclerViewP6 = P6();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            ie0.a.d(wxRecyclerViewP6, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusCardFeedsActivity", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Undefined", "scrollToPosition", "(I)V");
            wxRecyclerViewP6.Z0(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(wxRecyclerViewP6, "com/tencent/mm/plugin/textstatus/ui/TextStatusCardFeedsActivity", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Undefined", "scrollToPosition", "(I)V");
            P6().post(new a4(this));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TextStatus.TextStatusCardFeedsActivity", th6, "onConfigurationChanged err", new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r25) {
        /*
            Method dump skipped, instructions count: 1182
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.TextStatusCardFeedsActivity.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        TextStatusCardFeedsActivity$Companion$updateListener$1 textStatusCardFeedsActivity$Companion$updateListener$1;
        super.onDestroy();
        if (kotlin.jvm.internal.o.b(this.f163543e, "SCENE_DEFAULT") || kotlin.jvm.internal.o.b(this.f163543e, "SCENE_HISTORY_FEED")) {
            p64.y0 y0Var = p64.y0.f325511a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatusMusicFloatBallUtil", "markShouldShowTingFloatBall show: true", null);
            p64.y0.f325512b = true;
            if (((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Pa()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCardFeedsActivity", "onDestroy current task is playing", null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatusMusicFloatBallUtil", "setTingFloatBallState show: true", null);
                p64.y0.f325513c = true;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCardFeedsActivity", "onDestroy current task is not playing", null);
            }
            y0Var.a(true);
            zh1.x xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
            if (xVarDa != null) {
                xVarDa.n0(36, p64.y0.f325514d);
            }
        }
        if (!s44.r1.h() || (textStatusCardFeedsActivity$Companion$updateListener$1 = f163542s) == null) {
            return;
        }
        textStatusCardFeedsActivity$Companion$updateListener$1.dead();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        setRequestedOrientation(1);
        super.onResume();
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(cb.class);
        set.add(TextStatusCardFeedUIC.class);
        set.add(f64.i.class);
        set.add(j64.m.class);
    }
}
