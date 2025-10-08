package com.tencent.mm.plugin.ball.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import ji1.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013B#\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0012\u0010\u0015J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/ball/view/FloatBallButtonView;", "Lcom/tencent/mm/plugin/ball/view/BaseFloatBallButtonView;", "", "isLargeMode", "Loh5/f0;", "setLargeMode", "", "color", "setPlayButtonColor", "setDeleteButtonColor", "Landroid/view/View$OnClickListener;", "clickListener", "setOnPlayButtonClickListener", "setOnDeleteButtonClickListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FloatBallButtonView extends BaseFloatBallButtonView {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f88052d;

    /* renamed from: e, reason: collision with root package name */
    public WeImageView f88053e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f88054f;

    /* renamed from: g, reason: collision with root package name */
    public WeImageView f88055g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f88056h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatBallButtonView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.ball.view.BaseFloatBallButtonView
    public void a(BallInfo ballInfo) {
        o.g(ballInfo, "ballInfo");
        setLargeMode(ballInfo.f87641n == 1);
        BallInfo.BallButtonInfo ballButtonInfo = ballInfo.f87642o;
        boolean z16 = ballButtonInfo.f87658e;
        boolean z17 = ballButtonInfo.f87659f;
        WeImageView weImageView = this.f88053e;
        if (weImageView == null) {
            o.o("mPlayButton");
            throw null;
        }
        weImageView.setVisibility(z16 ? 0 : 8);
        ImageView imageView = this.f88052d;
        if (imageView == null) {
            o.o("mPlayButtonShadow");
            throw null;
        }
        imageView.setVisibility(z16 ? 0 : 8);
        WeImageView weImageView2 = this.f88053e;
        if (weImageView2 == null) {
            o.o("mPlayButton");
            throw null;
        }
        weImageView2.setEnabled(z17);
        setPlayButtonColor(ballButtonInfo.f87660g);
        boolean z18 = ballButtonInfo.f87661h;
        boolean z19 = ballButtonInfo.f87662i;
        WeImageView weImageView3 = this.f88055g;
        if (weImageView3 == null) {
            o.o("mDeleteButton");
            throw null;
        }
        weImageView3.setVisibility(z18 ? 0 : 8);
        ImageView imageView2 = this.f88054f;
        if (imageView2 == null) {
            o.o("mDelButtonShadow");
            throw null;
        }
        imageView2.setVisibility(z18 ? 0 : 8);
        WeImageView weImageView4 = this.f88055g;
        if (weImageView4 == null) {
            o.o("mDeleteButton");
            throw null;
        }
        weImageView4.setEnabled(z19);
        setDeleteButtonColor(ballButtonInfo.f87663m);
        boolean z26 = ballButtonInfo.f87657d;
        WeImageView weImageView5 = this.f88053e;
        if (weImageView5 == null) {
            o.o("mPlayButton");
            throw null;
        }
        weImageView5.setImageResource(z26 ? R.raw.float_ball_icon_pause_regular : R.raw.float_ball_icon_specialplay_regular);
        ImageView imageView3 = this.f88052d;
        if (imageView3 == null) {
            o.o("mPlayButtonShadow");
            throw null;
        }
        imageView3.setImageResource(z26 ? R.drawable.f38614cx0 : R.drawable.f38615cx1);
        WeImageView weImageView6 = this.f88053e;
        if (weImageView6 != null) {
            weImageView6.setContentDescription(z26 ? getResources().getString(R.string.f49075lg1) : getResources().getString(R.string.f49076lg2));
        } else {
            o.o("mPlayButton");
            throw null;
        }
    }

    public final void b(View view, int i16) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = e0.a(i16);
        layoutParams.height = e0.a(i16);
        view.setLayoutParams(layoutParams);
    }

    public final void setDeleteButtonColor(int i16) {
        WeImageView weImageView = this.f88055g;
        if (weImageView != null) {
            weImageView.setIconColor(i16);
        } else {
            o.o("mDeleteButton");
            throw null;
        }
    }

    public final void setLargeMode(boolean z16) {
        if (this.f88056h != z16) {
            this.f88056h = z16;
            if (z16) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = e0.a(getResources().getDimensionPixelSize(R.dimen.f37325zz));
                setLayoutParams(layoutParams);
                WeImageView weImageView = this.f88053e;
                if (weImageView == null) {
                    o.o("mPlayButton");
                    throw null;
                }
                b(weImageView, getResources().getDimensionPixelSize(R.dimen.f37327a01));
                WeImageView weImageView2 = this.f88055g;
                if (weImageView2 == null) {
                    o.o("mDeleteButton");
                    throw null;
                }
                b(weImageView2, getResources().getDimensionPixelSize(R.dimen.f37327a01));
                setBackgroundResource(R.drawable.f37681ek);
                ImageView imageView = this.f88054f;
                if (imageView == null) {
                    o.o("mDelButtonShadow");
                    throw null;
                }
                imageView.setVisibility(8);
                ImageView imageView2 = this.f88052d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    return;
                } else {
                    o.o("mPlayButtonShadow");
                    throw null;
                }
            }
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            layoutParams2.height = e0.a(getResources().getDimensionPixelSize(R.dimen.f37326a00));
            setLayoutParams(layoutParams2);
            WeImageView weImageView3 = this.f88053e;
            if (weImageView3 == null) {
                o.o("mPlayButton");
                throw null;
            }
            b(weImageView3, getResources().getDimensionPixelSize(R.dimen.f37328a02));
            WeImageView weImageView4 = this.f88055g;
            if (weImageView4 == null) {
                o.o("mDeleteButton");
                throw null;
            }
            b(weImageView4, getResources().getDimensionPixelSize(R.dimen.f37328a02));
            setBackground(null);
            ImageView imageView3 = this.f88054f;
            if (imageView3 == null) {
                o.o("mDelButtonShadow");
                throw null;
            }
            imageView3.setVisibility(0);
            ImageView imageView4 = this.f88052d;
            if (imageView4 == null) {
                o.o("mPlayButtonShadow");
                throw null;
            }
            imageView4.setVisibility(0);
            ImageView imageView5 = this.f88052d;
            if (imageView5 == null) {
                o.o("mPlayButtonShadow");
                throw null;
            }
            b(imageView5, getResources().getDimensionPixelSize(R.dimen.f37328a02));
            ImageView imageView6 = this.f88054f;
            if (imageView6 != null) {
                b(imageView6, getResources().getDimensionPixelSize(R.dimen.f37328a02));
            } else {
                o.o("mDelButtonShadow");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.ball.view.BaseFloatBallButtonView
    public void setOnDeleteButtonClickListener(View.OnClickListener onClickListener) {
        WeImageView weImageView = this.f88055g;
        if (weImageView != null) {
            weImageView.setOnClickListener(onClickListener);
        } else {
            o.o("mDeleteButton");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.ball.view.BaseFloatBallButtonView
    public void setOnPlayButtonClickListener(View.OnClickListener onClickListener) {
        WeImageView weImageView = this.f88053e;
        if (weImageView != null) {
            weImageView.setOnClickListener(onClickListener);
        } else {
            o.o("mPlayButton");
            throw null;
        }
    }

    public final void setPlayButtonColor(int i16) {
        WeImageView weImageView = this.f88053e;
        if (weImageView != null) {
            weImageView.setIconColor(i16);
        } else {
            o.o("mPlayButton");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallButtonView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        LayoutInflater.from(context).inflate(R.layout.f45252bo4, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.kwj);
        o.f(viewFindViewById, "findViewById(...)");
        this.f88053e = (WeImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.s0f);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f88052d = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.crz);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f88055g = (WeImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ri_);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f88054f = (ImageView) viewFindViewById4;
        WeImageView weImageView = this.f88055g;
        if (weImageView == null) {
            o.o("mDeleteButton");
            throw null;
        }
        weImageView.setContentDescription(getResources().getString(R.string.f49074lg0));
        int iA = e0.a(getResources().getDimensionPixelSize(R.dimen.f36464bn));
        WeImageView weImageView2 = this.f88053e;
        if (weImageView2 == null) {
            o.o("mPlayButton");
            throw null;
        }
        weImageView2.setPadding(iA, iA, iA, iA);
        ImageView imageView = this.f88052d;
        if (imageView == null) {
            o.o("mPlayButtonShadow");
            throw null;
        }
        imageView.setPadding(iA, iA, iA, iA);
        WeImageView weImageView3 = this.f88055g;
        if (weImageView3 == null) {
            o.o("mDeleteButton");
            throw null;
        }
        weImageView3.setPadding(iA, iA, iA, iA);
        ImageView imageView2 = this.f88054f;
        if (imageView2 != null) {
            imageView2.setPadding(iA, iA, iA, iA);
        } else {
            o.o("mDelButtonShadow");
            throw null;
        }
    }
}
