package iz2;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegGetInfoUI;
import com.tencent.mm.ui.base.MMClearEditText;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import com.tencent.mm.ui.widget.RoundCornerImageView;

/* loaded from: classes12.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchRegGetInfoUI f275219d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI) {
        super(0);
        this.f275219d = kidsWatchRegGetInfoUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f275219d.findViewById(R.id.hrb);
        int i16 = R.id.l7;
        ImageView imageView = (ImageView) q5.b.a(viewFindViewById, R.id.l7);
        if (imageView != null) {
            i16 = R.id.a9n;
            RoundCornerImageView roundCornerImageView = (RoundCornerImageView) q5.b.a(viewFindViewById, R.id.a9n);
            if (roundCornerImageView != null) {
                i16 = R.id.atb;
                LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.atb);
                if (linearLayout != null) {
                    i16 = R.id.auy;
                    View viewA = q5.b.a(viewFindViewById, R.id.auy);
                    if (viewA != null) {
                        i16 = R.id.b75;
                        LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.b75);
                        if (linearLayout2 != null) {
                            i16 = R.id.bu4;
                            RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(viewFindViewById, R.id.bu4);
                            if (relativeLayout != null) {
                                i16 = R.id.gxl;
                                KidsWatchHeadComponent kidsWatchHeadComponent = (KidsWatchHeadComponent) q5.b.a(viewFindViewById, R.id.gxl);
                                if (kidsWatchHeadComponent != null) {
                                    i16 = R.id.had;
                                    LinearLayout linearLayout3 = (LinearLayout) q5.b.a(viewFindViewById, R.id.had);
                                    if (linearLayout3 != null) {
                                        i16 = R.id.hdb;
                                        InputPanelLinearLayout inputPanelLinearLayout = (InputPanelLinearLayout) q5.b.a(viewFindViewById, R.id.hdb);
                                        if (inputPanelLinearLayout != null) {
                                            RelativeLayout relativeLayout2 = (RelativeLayout) viewFindViewById;
                                            i16 = R.id.huk;
                                            CheckBox checkBox = (CheckBox) q5.b.a(viewFindViewById, R.id.huk);
                                            if (checkBox != null) {
                                                i16 = R.id.hul;
                                                TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.hul);
                                                if (textView != null) {
                                                    i16 = R.id.hum;
                                                    LinearLayout linearLayout4 = (LinearLayout) q5.b.a(viewFindViewById, R.id.hum);
                                                    if (linearLayout4 != null) {
                                                        i16 = R.id.jmp;
                                                        MMClearEditText mMClearEditText = (MMClearEditText) q5.b.a(viewFindViewById, R.id.jmp);
                                                        if (mMClearEditText != null) {
                                                            i16 = R.id.kb6;
                                                            MMClearEditText mMClearEditText2 = (MMClearEditText) q5.b.a(viewFindViewById, R.id.kb6);
                                                            if (mMClearEditText2 != null) {
                                                                i16 = R.id.lrf;
                                                                Button button = (Button) q5.b.a(viewFindViewById, R.id.lrf);
                                                                if (button != null) {
                                                                    i16 = R.id.mc5;
                                                                    ScrollView scrollView = (ScrollView) q5.b.a(viewFindViewById, R.id.mc5);
                                                                    if (scrollView != null) {
                                                                        return new fz2.h(relativeLayout2, imageView, roundCornerImageView, linearLayout, viewA, linearLayout2, relativeLayout, kidsWatchHeadComponent, linearLayout3, inputPanelLinearLayout, relativeLayout2, checkBox, textView, linearLayout4, mMClearEditText, mMClearEditText2, button, scrollView);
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
