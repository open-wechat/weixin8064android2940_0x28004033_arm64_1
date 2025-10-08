package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\b\u0015\u0010\u0016B'\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\b\u0015\u0010\u0019R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidAudioCardViewManager;", "Landroid/widget/FrameLayout;", "Lcom/tencent/mm/plugin/setting/ui/setting/nc;", "d", "Lcom/tencent/mm/plugin/setting/ui/setting/nc;", "getPlayFinishedListener", "()Lcom/tencent/mm/plugin/setting/ui/setting/nc;", "setPlayFinishedListener", "(Lcom/tencent/mm/plugin/setting/ui/setting/nc;)V", "playFinishedListener", "", "e", "Z", "isAutoPlay", "()Z", "setAutoPlay", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SettingsHearingAidAudioCardViewManager extends FrameLayout {

    /* renamed from: d, reason: from kotlin metadata */
    public nc playFinishedListener;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isAutoPlay;

    /* renamed from: f */
    public boolean f151012f;

    /* renamed from: g */
    public int f151013g;

    /* renamed from: h */
    public boolean f151014h;

    /* renamed from: i */
    public final ArrayList f151015i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SettingsHearingAidAudioCardViewManager(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final void a(SettingsHearingAidAudioCardView... audioCardViews) {
        kotlin.jvm.internal.o.g(audioCardViews, "audioCardViews");
        LinearLayout linearLayout = new LinearLayout(getContext());
        int i16 = 0;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        ArrayList arrayList = this.f151015i;
        linearLayout.setVisibility(arrayList.size() == 0 ? 0 : 8);
        int length = audioCardViews.length;
        int i17 = 0;
        while (i16 < length) {
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView = audioCardViews[i16];
            int i18 = i17 + 1;
            ViewGroup.LayoutParams layoutParams = settingsHearingAidAudioCardView.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams != null ? new LinearLayout.LayoutParams(layoutParams) : new LinearLayout.LayoutParams(-2, -1);
            layoutParams2.weight = 1.0f;
            if (i17 != audioCardViews.length - 1) {
                layoutParams2.rightMargin = is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.c9) / 2;
            } else if (i17 != 0) {
                layoutParams2.leftMargin = is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.c9) / 2;
            }
            settingsHearingAidAudioCardView.setLayoutParams(layoutParams2);
            linearLayout.addView(settingsHearingAidAudioCardView);
            settingsHearingAidAudioCardView.setOnStateChangedCallback(new pc(this));
            settingsHearingAidAudioCardView.setOnHasPlayedCallback(new rc(this));
            i16++;
            i17 = i18;
        }
        linearLayout.requestLayout();
        arrayList.add(linearLayout);
        addView(linearLayout);
    }

    public final void b(int i16) throws IllegalStateException, IOException, IllegalArgumentException {
        ArrayList arrayList = this.f151015i;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((LinearLayout) it.next()).setVisibility(8);
        }
        ((LinearLayout) arrayList.get(i16)).setVisibility(0);
        this.f151013g = i16;
        if (this.isAutoPlay) {
            this.f151012f = true;
            Object obj = arrayList.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            Object objJ = vk5.d0.j(new g4.u1((ViewGroup) obj));
            kotlin.jvm.internal.o.e(objJ, "null cannot be cast to non-null type com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardView");
            int i17 = SettingsHearingAidAudioCardView.f150995u;
            ((SettingsHearingAidAudioCardView) objJ).a(false);
        }
    }

    public final void c() {
        Iterator it = this.f151015i.iterator();
        while (it.hasNext()) {
            g4.w1 w1Var = new g4.w1((LinearLayout) it.next());
            while (w1Var.hasNext()) {
                View view = (View) w1Var.next();
                kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardView");
                int i16 = SettingsHearingAidAudioCardView.f150995u;
                ((SettingsHearingAidAudioCardView) view).b(false);
            }
        }
    }

    public final void d(boolean z16) {
        if (this.f151014h) {
            return;
        }
        if (!z16 || this.f151013g < getChildCount() - 1) {
            if (z16 || this.f151013g != 0) {
                this.f151014h = true;
                int i16 = z16 ? this.f151013g + 1 : this.f151013g - 1;
                ArrayList arrayList = this.f151015i;
                Object obj = arrayList.get(this.f151013g);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                g4.w1 w1Var = new g4.w1((ViewGroup) obj);
                while (w1Var.hasNext()) {
                    View view = (View) w1Var.next();
                    kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardView");
                    int i17 = SettingsHearingAidAudioCardView.f150995u;
                    ((SettingsHearingAidAudioCardView) view).b(false);
                }
                ((LinearLayout) arrayList.get(i16)).setAlpha(0.0f);
                ((LinearLayout) arrayList.get(i16)).setVisibility(0);
                Object obj2 = arrayList.get(this.f151013g);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                kw4.a.c((View) obj2, 0, 0L, new tc(this, i16), 3, null);
            }
        }
    }

    public final nc getPlayFinishedListener() {
        return this.playFinishedListener;
    }

    public final void setAutoPlay(boolean z16) {
        this.isAutoPlay = z16;
    }

    public final void setPlayFinishedListener(nc ncVar) {
        this.playFinishedListener = ncVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsHearingAidAudioCardViewManager(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f151015i = new ArrayList();
    }
}
