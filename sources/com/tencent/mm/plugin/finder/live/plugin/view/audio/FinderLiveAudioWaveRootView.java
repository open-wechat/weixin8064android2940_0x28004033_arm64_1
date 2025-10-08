package com.tencent.mm.plugin.finder.live.plugin.view.audio;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010&\u001a\u00020\u0002\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u00a2\u0006\u0004\b)\u0010*B#\b\u0016\u0012\u0006\u0010&\u001a\u00020\u0002\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\u0006\u0010,\u001a\u00020+\u00a2\u0006\u0004\b)\u0010-R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$\u00a8\u0006."}, d2 = {"Lcom/tencent/mm/plugin/finder/live/plugin/view/audio/FinderLiveAudioWaveRootView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "e", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mContext", "Landroid/view/View;", "f", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "setRoot", "(Landroid/view/View;)V", "root", "Lcom/tencent/mm/plugin/finder/live/plugin/view/audio/FinderLiveAudioWaveView;", "g", "Lcom/tencent/mm/plugin/finder/live/plugin/view/audio/FinderLiveAudioWaveView;", "getLeftWave", "()Lcom/tencent/mm/plugin/finder/live/plugin/view/audio/FinderLiveAudioWaveView;", "setLeftWave", "(Lcom/tencent/mm/plugin/finder/live/plugin/view/audio/FinderLiveAudioWaveView;)V", "leftWave", "h", "getRightWave", "setRightWave", "rightWave", "Landroid/widget/TextView;", "i", "Landroid/widget/TextView;", "getTitleTxt", "()Landroid/widget/TextView;", "setTitleTxt", "(Landroid/widget/TextView;)V", "titleTxt", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveAudioWaveRootView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f108712d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public Context mContext;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public View root;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public FinderLiveAudioWaveView leftWave;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public FinderLiveAudioWaveView rightWave;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public TextView titleTxt;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveAudioWaveRootView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final FinderLiveAudioWaveView getLeftWave() {
        return this.leftWave;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final FinderLiveAudioWaveView getRightWave() {
        return this.rightWave;
    }

    public final View getRoot() {
        return this.root;
    }

    public final TextView getTitleTxt() {
        return this.titleTxt;
    }

    public final void setLeftWave(FinderLiveAudioWaveView finderLiveAudioWaveView) {
        o.g(finderLiveAudioWaveView, "<set-?>");
        this.leftWave = finderLiveAudioWaveView;
    }

    public final void setMContext(Context context) {
        o.g(context, "<set-?>");
        this.mContext = context;
    }

    public final void setRightWave(FinderLiveAudioWaveView finderLiveAudioWaveView) {
        o.g(finderLiveAudioWaveView, "<set-?>");
        this.rightWave = finderLiveAudioWaveView;
    }

    public final void setRoot(View view) {
        o.g(view, "<set-?>");
        this.root = view;
    }

    public final void setTitleTxt(TextView textView) {
        o.g(textView, "<set-?>");
        this.titleTxt = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveAudioWaveRootView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f108712d = "FinderLiveAudioWaveRootView";
        this.mContext = context;
        View viewInflate = View.inflate(context, R.layout.f44946ao2, this);
        o.f(viewInflate, "inflate(...)");
        this.root = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.f43816pg4);
        o.f(viewFindViewById, "findViewById(...)");
        this.leftWave = (FinderLiveAudioWaveView) viewFindViewById;
        View viewFindViewById2 = this.root.findViewById(R.id.f43817pg5);
        o.f(viewFindViewById2, "findViewById(...)");
        this.rightWave = (FinderLiveAudioWaveView) viewFindViewById2;
        View viewFindViewById3 = this.root.findViewById(R.id.pg6);
        o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.titleTxt = textView;
        sj.a(textView);
    }
}
