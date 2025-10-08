package com.tencent.mm.plugin.recordvideo.plugin.cropvideo;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.segment.RecyclerThumbSeekBar;
import com.tencent.mm.ui.ad;
import di5.p;
import is4.a;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mi3.q;
import oh5.g;
import oh5.h;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/\u00a2\u0006\u0004\b1\u00102B!\b\u0016\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00103\u001a\u00020\u0002\u00a2\u0006\u0004\b1\u00104J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010&\u001a\u00020 2\u0006\u0010!\u001a\u00020 8\u0006@BX\u0086\u000e\u00a2\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R#\u0010,\u001a\n (*\u0004\u0018\u00010'0'8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+\u00a8\u00065"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/cropvideo/EditVideoSeekBarView;", "Landroid/widget/LinearLayout;", "", "h", "Loh5/f0;", "setSeekBarHeight", "", "color", "setTextColor", "Lcom/tencent/mm/plugin/mmsight/segment/h;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setThumbBarSeekListener", "Landroid/view/View$OnClickListener;", "onClickListener", "setFinishButtonClickListener", "setCancelButtonClickListener", "Lcom/tencent/mm/plugin/mmsight/segment/RecyclerThumbSeekBar;", "d", "Lcom/tencent/mm/plugin/mmsight/segment/RecyclerThumbSeekBar;", "getRecyclerThumbSeekBar", "()Lcom/tencent/mm/plugin/mmsight/segment/RecyclerThumbSeekBar;", "setRecyclerThumbSeekBar", "(Lcom/tencent/mm/plugin/mmsight/segment/RecyclerThumbSeekBar;)V", "recyclerThumbSeekBar", "Landroid/widget/Button;", "f", "Landroid/widget/Button;", "getFinishButton", "()Landroid/widget/Button;", "setFinishButton", "(Landroid/widget/Button;)V", "finishButton", "", "<set-?>", "g", "Z", "getHasInit", "()Z", "hasInit", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "Loh5/g;", "getCropTimeTv", "()Landroid/widget/TextView;", "cropTimeTv", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class EditVideoSeekBarView extends LinearLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f146516m = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public RecyclerThumbSeekBar recyclerThumbSeekBar;

    /* renamed from: e, reason: collision with root package name */
    public final Button f146518e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Button finishButton;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public boolean hasInit;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g cropTimeTv;

    /* renamed from: i, reason: collision with root package name */
    public p f146522i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditVideoSeekBarView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.cropTimeTv = h.a(new mi3.p(this));
        View viewInflate = ad.b(getContext()).inflate(R.layout.d3q, (ViewGroup) this, true);
        o.e(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        View viewFindViewById = findViewById(R.id.p0o);
        o.f(viewFindViewById, "findViewById(...)");
        this.recyclerThumbSeekBar = (RecyclerThumbSeekBar) viewFindViewById;
        this.f146518e = (Button) findViewById(R.id.d6s);
        this.finishButton = (Button) findViewById(R.id.d6w);
    }

    private final TextView getCropTimeTv() {
        return (TextView) this.cropTimeTv.getValue();
    }

    public final void a(String path, int i16, int i17, p pVar) {
        o.g(path, "path");
        if (this.hasInit) {
            return;
        }
        this.hasInit = true;
        this.f146522i = pVar;
        this.recyclerThumbSeekBar.f(path);
        VideoTransPara videoTransPara = new VideoTransPara();
        videoTransPara.f66757h = i16 / 1000;
        videoTransPara.f66758i = i17;
        this.recyclerThumbSeekBar.setVideoTransPara(videoTransPara);
        this.recyclerThumbSeekBar.setOnPreparedListener(new mi3.o(this));
    }

    public final void b() {
        this.hasInit = false;
        this.recyclerThumbSeekBar.g();
        ViewParent parent = this.recyclerThumbSeekBar.getParent();
        if (parent instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) parent;
            int iIndexOfChild = linearLayout.indexOfChild(this.recyclerThumbSeekBar);
            ViewGroup.LayoutParams layoutParams = this.recyclerThumbSeekBar.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            linearLayout.removeView(this.recyclerThumbSeekBar);
            RecyclerThumbSeekBar recyclerThumbSeekBar = new RecyclerThumbSeekBar(getContext());
            this.recyclerThumbSeekBar = recyclerThumbSeekBar;
            linearLayout.addView(recyclerThumbSeekBar, iIndexOfChild, (LinearLayout.LayoutParams) layoutParams);
        }
    }

    public final void c(float f16, float f17) {
        if (this.f146522i == null) {
            return;
        }
        getCropTimeTv().setVisibility(0);
        p pVar = this.f146522i;
        o.d(pVar);
        int iIntValue = (((Number) pVar.invoke(Float.valueOf(f16), Float.valueOf(f17))).intValue() + 500) / 1000;
        TextView cropTimeTv = getCropTimeTv();
        String str = String.format(Locale.US, "%01d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue / 60), Integer.valueOf(iIntValue % 60)}, 2));
        o.f(str, "format(...)");
        cropTimeTv.setText(str);
        int width = getCropTimeTv().getWidth();
        if (width == 0) {
            width = a.h(getContext(), R.dimen.f36526d7);
        }
        getCropTimeTv().setTranslationX(this.recyclerThumbSeekBar.getRightSliderPosition() - (width / 2));
    }

    public final Button getFinishButton() {
        return this.finishButton;
    }

    public final boolean getHasInit() {
        return this.hasInit;
    }

    public final RecyclerThumbSeekBar getRecyclerThumbSeekBar() {
        return this.recyclerThumbSeekBar;
    }

    public final void setCancelButtonClickListener(View.OnClickListener onClickListener) {
        o.g(onClickListener, "onClickListener");
        Button button = this.f146518e;
        o.d(button);
        button.setOnClickListener(onClickListener);
    }

    public final void setFinishButton(Button button) {
        this.finishButton = button;
    }

    public final void setFinishButtonClickListener(View.OnClickListener onClickListener) {
        o.g(onClickListener, "onClickListener");
        Button button = this.finishButton;
        o.d(button);
        button.setOnClickListener(onClickListener);
    }

    public final void setRecyclerThumbSeekBar(RecyclerThumbSeekBar recyclerThumbSeekBar) {
        o.g(recyclerThumbSeekBar, "<set-?>");
        this.recyclerThumbSeekBar = recyclerThumbSeekBar;
    }

    public final void setSeekBarHeight(int i16) {
        ViewGroup.LayoutParams layoutParams = this.recyclerThumbSeekBar.getLayoutParams();
        layoutParams.height = i16;
        this.recyclerThumbSeekBar.setLayoutParams(layoutParams);
    }

    public final void setTextColor(String str) {
        if (str != null) {
            Button button = this.finishButton;
            o.d(button);
            button.setTextColor(Color.parseColor(str));
        }
    }

    public final void setThumbBarSeekListener(com.tencent.mm.plugin.mmsight.segment.h listener) {
        o.g(listener, "listener");
        this.recyclerThumbSeekBar.setThumbBarSeekListener(new q(listener, this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditVideoSeekBarView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.cropTimeTv = h.a(new mi3.p(this));
        View viewInflate = ad.b(getContext()).inflate(R.layout.d3q, (ViewGroup) this, true);
        o.e(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        View viewFindViewById = findViewById(R.id.p0o);
        o.f(viewFindViewById, "findViewById(...)");
        this.recyclerThumbSeekBar = (RecyclerThumbSeekBar) viewFindViewById;
        this.f146518e = (Button) findViewById(R.id.d6s);
        this.finishButton = (Button) findViewById(R.id.d6w);
    }
}
