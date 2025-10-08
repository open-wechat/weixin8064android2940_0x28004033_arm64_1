package r22;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import y32.r0;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f341540d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar) {
        super(0);
        this.f341540d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f341540d.findViewById(R.id.cg7);
        int i16 = R.id.a85;
        ImageView imageView = (ImageView) q5.b.a(viewFindViewById, R.id.a85);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById;
            i16 = R.id.fx3;
            FrameLayout frameLayout = (FrameLayout) q5.b.a(viewFindViewById, R.id.fx3);
            if (frameLayout != null) {
                i16 = R.id.rbh;
                ImageView imageView2 = (ImageView) q5.b.a(viewFindViewById, R.id.rbh);
                if (imageView2 != null) {
                    i16 = R.id.rbi;
                    TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.rbi);
                    if (textView != null) {
                        i16 = R.id.rbj;
                        ImageView imageView3 = (ImageView) q5.b.a(viewFindViewById, R.id.rbj);
                        if (imageView3 != null) {
                            i16 = R.id.rbk;
                            LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.rbk);
                            if (linearLayout != null) {
                                i16 = R.id.rbl;
                                TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.rbl);
                                if (textView2 != null) {
                                    i16 = R.id.rbm;
                                    LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.rbm);
                                    if (linearLayout2 != null) {
                                        i16 = R.id.rbn;
                                        TextView textView3 = (TextView) q5.b.a(viewFindViewById, R.id.rbn);
                                        if (textView3 != null) {
                                            i16 = R.id.odn;
                                            LinearLayout linearLayout3 = (LinearLayout) q5.b.a(viewFindViewById, R.id.odn);
                                            if (linearLayout3 != null) {
                                                i16 = R.id.odo;
                                                TextView textView4 = (TextView) q5.b.a(viewFindViewById, R.id.odo);
                                                if (textView4 != null) {
                                                    i16 = R.id.odq;
                                                    TextView textView5 = (TextView) q5.b.a(viewFindViewById, R.id.odq);
                                                    if (textView5 != null) {
                                                        i16 = R.id.odr;
                                                        TextView textView6 = (TextView) q5.b.a(viewFindViewById, R.id.odr);
                                                        if (textView6 != null) {
                                                            i16 = R.id.ods;
                                                            ImageView imageView4 = (ImageView) q5.b.a(viewFindViewById, R.id.ods);
                                                            if (imageView4 != null) {
                                                                i16 = R.id.odt;
                                                                RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) q5.b.a(viewFindViewById, R.id.odt);
                                                                if (roundedCornerFrameLayout != null) {
                                                                    i16 = R.id.odu;
                                                                    TextView textView7 = (TextView) q5.b.a(viewFindViewById, R.id.odu);
                                                                    if (textView7 != null) {
                                                                        return new r0(constraintLayout, imageView, constraintLayout, frameLayout, imageView2, textView, imageView3, linearLayout, textView2, linearLayout2, textView3, linearLayout3, textView4, textView5, textView6, imageView4, roundedCornerFrameLayout, textView7);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
