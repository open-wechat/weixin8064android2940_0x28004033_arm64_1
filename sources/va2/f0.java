package va2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import java.util.ArrayList;
import md2.k4;
import org.json.JSONException;
import qb2.h4;
import v72.e1;
import wa2.m0;
import wa2.n0;
import wa2.o0;
import yc2.f4;

/* loaded from: classes14.dex */
public class f0 extends gb2.m implements View.OnClickListener {
    public final Drawable A;

    /* renamed from: t, reason: collision with root package name */
    public int f380566t;

    /* renamed from: u, reason: collision with root package name */
    public final v72.b0 f380567u;

    /* renamed from: v, reason: collision with root package name */
    public final RoundCornerRelativeLayout f380568v;

    /* renamed from: w, reason: collision with root package name */
    public final TextView f380569w;

    /* renamed from: x, reason: collision with root package name */
    public Drawable f380570x;

    /* renamed from: y, reason: collision with root package name */
    public final Drawable f380571y;

    /* renamed from: z, reason: collision with root package name */
    public final Drawable f380572z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service, 4);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        v72.b0 b0VarA = v72.b0.a(ad.b(context), this, false);
        this.f380567u = b0VarA;
        e1 e1Var = b0VarA.f379647b;
        RoundCornerRelativeLayout roundCornerRelativeLayout = e1Var.f379686a;
        kotlin.jvm.internal.o.f(roundCornerRelativeLayout, "getRoot(...)");
        this.f380568v = roundCornerRelativeLayout;
        TextView tagTextView = e1Var.f379687b;
        kotlin.jvm.internal.o.f(tagTextView, "tagTextView");
        this.f380569w = tagTextView;
        this.f380571y = context.getResources().getDrawable(R.color.f35924af4);
        this.f380572z = context.getResources().getDrawable(R.color.af6);
        this.A = context.getResources().getDrawable(R.color.f35926af5);
        ConstraintLayout constraintLayout = b0VarA.f379646a;
        addView(constraintLayout);
        if (pluginAbility.K() == n0.f390170d) {
            constraintLayout.setOnClickListener(this);
        }
        pluginAbility.Y().b(new e0(this));
    }

    private final Drawable getTeamTagDrawable() {
        l92.h hVar;
        wa2.k0 k0VarY = getPluginAbility().Y();
        l92.a bindMicData = getBindMicData();
        if (k0VarY.d((bindMicData == null || (hVar = bindMicData.f296807b) == null) ? 0 : hVar.f296835e)) {
            Drawable drawable = this.f380572z;
            kotlin.jvm.internal.o.d(drawable);
            return drawable;
        }
        Drawable drawable2 = this.A;
        kotlin.jvm.internal.o.d(drawable2);
        return drawable2;
    }

    @Override // wa2.l0
    public void g() {
        r(this.f380567u.f379649d, this.f380569w, this.f380568v);
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ViewGroup getGiftRootView() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLuckyMoneyRootView() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    @Override // wa2.i
    public Drawable getTagLayoutBackgroundDrawable() {
        h4 h4VarG = getPluginAbility().Y().G();
        n0 n0VarK = getPluginAbility().K();
        n0 n0Var = n0.f390170d;
        Drawable drawable = this.f380571y;
        if (n0VarK != n0Var && getPluginAbility().K() != n0.f390171e) {
            int iA = getPluginAbility().Y().a();
            if ((iA == 5 || iA == 4) && getCurWidgetMode() == be2.a.f14711r) {
                if (iA == 5) {
                    return getTeamTagDrawable();
                }
                kotlin.jvm.internal.o.d(drawable);
                return drawable;
            }
        } else if (h4VarG != null && getCurWidgetMode() == be2.a.f14711r) {
            if (h4VarG.f334440g == 2) {
                return getTeamTagDrawable();
            }
            kotlin.jvm.internal.o.d(drawable);
            return drawable;
        }
        Drawable drawable2 = this.f380570x;
        if (drawable2 != null) {
            return drawable2;
        }
        Drawable tagLayoutBackgroundDrawable = super.getTagLayoutBackgroundDrawable();
        kotlin.jvm.internal.o.f(tagLayoutBackgroundDrawable, "getTagLayoutBackgroundDrawable(...)");
        return tagLayoutBackgroundDrawable;
    }

    @Override // wa2.i
    public String getTagString() {
        return "GrabRequestWidget";
    }

    @Override // wa2.i
    public int getTagTextColor() {
        return getContext().getResources().getColor(R.color.f35938q4);
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    @Override // gb2.m, wa2.i
    public void l(be2.a widgetMode, l92.a data) {
        kotlin.jvm.internal.o.g(widgetMode, "widgetMode");
        kotlin.jvm.internal.o.g(data, "data");
        super.l(widgetMode, data);
        this.f380566t = data.f296807b.f296835e;
        v72.b0 b0Var = this.f380567u;
        b0Var.f379650e.setText(k4.f304092a.B1() ? getContext().getResources().getString(R.string.lko) : getContext().getResources().getString(R.string.dw8));
        b0Var.f379648c.setImageResource(R.raw.icons_outlined_add);
        b0Var.f379649d.setBackgroundResource(R.drawable.c3m);
        r(b0Var.f379649d, this.f380569w, this.f380568v);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        o0 service;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/voiceroom/widget/FinderLiveVoiceRoomGrabWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id6 = this.f380567u.f379646a.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            if (k4.f304092a.A1()) {
                qa2.s.g(qa2.s.f334078a, f4.f433864e, null, 0, 0, 14, null);
                l92.a bindMicData = getBindMicData();
                if (bindMicData != null && (service = getService()) != null) {
                    service.f(bindMicData);
                }
            } else {
                o0 service2 = getService();
                if (service2 != null) {
                    service2.R(this.f380566t);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/voiceroom/widget/FinderLiveVoiceRoomGrabWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
