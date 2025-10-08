package qs1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader.ui.GameCloudAppDownloadUI;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ GameCloudAppDownloadUI f339465d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(GameCloudAppDownloadUI gameCloudAppDownloadUI) {
        super(0);
        this.f339465d = gameCloudAppDownloadUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewInflate = LayoutInflater.from(this.f339465d.getContext()).inflate(R.layout.bf9, (ViewGroup) null, false);
        int i16 = R.id.azd;
        Button button = (Button) q5.b.a(viewInflate, R.id.azd);
        if (button != null) {
            i16 = R.id.aze;
            Button button2 = (Button) q5.b.a(viewInflate, R.id.aze);
            if (button2 != null) {
                i16 = R.id.j2i;
                Button button3 = (Button) q5.b.a(viewInflate, R.id.j2i);
                if (button3 != null) {
                    i16 = R.id.j53;
                    LinearLayout linearLayout = (LinearLayout) q5.b.a(viewInflate, R.id.j53);
                    if (linearLayout != null) {
                        i16 = R.id.j55;
                        Button button4 = (Button) q5.b.a(viewInflate, R.id.j55);
                        if (button4 != null) {
                            i16 = R.id.r5y;
                            LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewInflate, R.id.r5y);
                            if (linearLayout2 != null) {
                                i16 = R.id.r5z;
                                WeImageView weImageView = (WeImageView) q5.b.a(viewInflate, R.id.r5z);
                                if (weImageView != null) {
                                    i16 = R.id.hku;
                                    ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.hku);
                                    if (imageView != null) {
                                        i16 = R.id.hkw;
                                        MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) q5.b.a(viewInflate, R.id.hkw);
                                        if (mMRoundCornerImageView != null) {
                                            i16 = R.id.r7s;
                                            LinearLayout linearLayout3 = (LinearLayout) q5.b.a(viewInflate, R.id.r7s);
                                            if (linearLayout3 != null) {
                                                i16 = R.id.r7t;
                                                LinearLayout linearLayout4 = (LinearLayout) q5.b.a(viewInflate, R.id.r7t);
                                                if (linearLayout4 != null) {
                                                    i16 = R.id.r7u;
                                                    LinearLayout linearLayout5 = (LinearLayout) q5.b.a(viewInflate, R.id.r7u);
                                                    if (linearLayout5 != null) {
                                                        i16 = R.id.r94;
                                                        TextView textView = (TextView) q5.b.a(viewInflate, R.id.r94);
                                                        if (textView != null) {
                                                            i16 = R.id.okx;
                                                            TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.okx);
                                                            if (textView2 != null) {
                                                                i16 = R.id.oky;
                                                                TextView textView3 = (TextView) q5.b.a(viewInflate, R.id.oky);
                                                                if (textView3 != null) {
                                                                    i16 = R.id.oma;
                                                                    TextView textView4 = (TextView) q5.b.a(viewInflate, R.id.oma);
                                                                    if (textView4 != null) {
                                                                        i16 = R.id.r98;
                                                                        TextView textView5 = (TextView) q5.b.a(viewInflate, R.id.r98);
                                                                        if (textView5 != null) {
                                                                            i16 = R.id.onn;
                                                                            TextView textView6 = (TextView) q5.b.a(viewInflate, R.id.onn);
                                                                            if (textView6 != null) {
                                                                                i16 = R.id.r99;
                                                                                TextView textView7 = (TextView) q5.b.a(viewInflate, R.id.r99);
                                                                                if (textView7 != null) {
                                                                                    return new is1.a((LinearLayout) viewInflate, button, button2, button3, linearLayout, button4, linearLayout2, weImageView, imageView, mMRoundCornerImageView, linearLayout3, linearLayout4, linearLayout5, textView, textView2, textView3, textView4, textView5, textView6, textView7);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }
}
