package v72;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.gift.widget.FinderRandomAnimTextView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes14.dex */
public final class o0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f379909a;

    /* renamed from: b, reason: collision with root package name */
    public final View f379910b;

    public o0(ConstraintLayout constraintLayout, View view, FinderRandomAnimTextView finderRandomAnimTextView, FinderLiveGiftTextView finderLiveGiftTextView, TextView textView, TextView textView2, ConstraintLayout constraintLayout2, MMPAGView mMPAGView, ConstraintLayout constraintLayout3, LinearLayout linearLayout, TextView textView3, FrameLayout frameLayout) {
        this.f379909a = constraintLayout;
        this.f379910b = view;
    }

    public static o0 a(View view) {
        int i16 = R.id.agx;
        View viewA = q5.b.a(view, R.id.agx);
        if (viewA != null) {
            i16 = R.id.ezq;
            FinderRandomAnimTextView finderRandomAnimTextView = (FinderRandomAnimTextView) q5.b.a(view, R.id.ezq);
            if (finderRandomAnimTextView != null) {
                i16 = R.id.ezr;
                FinderLiveGiftTextView finderLiveGiftTextView = (FinderLiveGiftTextView) q5.b.a(view, R.id.ezr);
                if (finderLiveGiftTextView != null) {
                    i16 = R.id.ezs;
                    TextView textView = (TextView) q5.b.a(view, R.id.ezs);
                    if (textView != null) {
                        i16 = R.id.ezt;
                        TextView textView2 = (TextView) q5.b.a(view, R.id.ezt);
                        if (textView2 != null) {
                            i16 = R.id.ezv;
                            ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(view, R.id.ezv);
                            if (constraintLayout != null) {
                                i16 = R.id.ezw;
                                MMPAGView mMPAGView = (MMPAGView) q5.b.a(view, R.id.ezw);
                                if (mMPAGView != null) {
                                    i16 = R.id.faj;
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) q5.b.a(view, R.id.faj);
                                    if (constraintLayout2 != null) {
                                        i16 = R.id.f42643qn4;
                                        LinearLayout linearLayout = (LinearLayout) q5.b.a(view, R.id.f42643qn4);
                                        if (linearLayout != null) {
                                            i16 = R.id.f42644qn5;
                                            TextView textView3 = (TextView) q5.b.a(view, R.id.f42644qn5);
                                            if (textView3 != null) {
                                                i16 = R.id.o4j;
                                                FrameLayout frameLayout = (FrameLayout) q5.b.a(view, R.id.o4j);
                                                if (frameLayout != null) {
                                                    return new o0((ConstraintLayout) view, viewA, finderRandomAnimTextView, finderLiveGiftTextView, textView, textView2, constraintLayout, mMPAGView, constraintLayout2, linearLayout, textView3, frameLayout);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f379909a;
    }
}
