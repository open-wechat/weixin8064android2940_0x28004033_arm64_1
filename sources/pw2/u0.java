package pw2;

import android.view.View;
import android.widget.Button;
import android.widget.ScrollView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gamelife.ui.TestUI;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TestUI f331342d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(TestUI testUI) {
        super(0);
        this.f331342d = testUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f331342d.findViewById(R.id.gpu);
        int i16 = R.id.b5m;
        Button button = (Button) q5.b.a(viewFindViewById, R.id.b5m);
        if (button != null) {
            i16 = R.id.bxk;
            Button button2 = (Button) q5.b.a(viewFindViewById, R.id.bxk);
            if (button2 != null) {
                i16 = R.id.ciu;
                Button button3 = (Button) q5.b.a(viewFindViewById, R.id.ciu);
                if (button3 != null) {
                    i16 = R.id.ct8;
                    Button button4 = (Button) q5.b.a(viewFindViewById, R.id.ct8);
                    if (button4 != null) {
                        i16 = R.id.d25;
                        Button button5 = (Button) q5.b.a(viewFindViewById, R.id.d25);
                        if (button5 != null) {
                            i16 = R.id.e46;
                            Button button6 = (Button) q5.b.a(viewFindViewById, R.id.e46);
                            if (button6 != null) {
                                i16 = R.id.gmz;
                                MMEditText mMEditText = (MMEditText) q5.b.a(viewFindViewById, R.id.gmz);
                                if (mMEditText != null) {
                                    ScrollView scrollView = (ScrollView) viewFindViewById;
                                    i16 = R.id.gqt;
                                    Button button7 = (Button) q5.b.a(viewFindViewById, R.id.gqt);
                                    if (button7 != null) {
                                        i16 = R.id.gqu;
                                        Button button8 = (Button) q5.b.a(viewFindViewById, R.id.gqu);
                                        if (button8 != null) {
                                            i16 = R.id.gqv;
                                            Button button9 = (Button) q5.b.a(viewFindViewById, R.id.gqv);
                                            if (button9 != null) {
                                                i16 = R.id.gr4;
                                                Button button10 = (Button) q5.b.a(viewFindViewById, R.id.gr4);
                                                if (button10 != null) {
                                                    i16 = R.id.mm5;
                                                    Button button11 = (Button) q5.b.a(viewFindViewById, R.id.mm5);
                                                    if (button11 != null) {
                                                        i16 = R.id.mne;
                                                        Button button12 = (Button) q5.b.a(viewFindViewById, R.id.mne);
                                                        if (button12 != null) {
                                                            i16 = R.id.mnf;
                                                            Button button13 = (Button) q5.b.a(viewFindViewById, R.id.mnf);
                                                            if (button13 != null) {
                                                                i16 = R.id.mno;
                                                                Button button14 = (Button) q5.b.a(viewFindViewById, R.id.mno);
                                                                if (button14 != null) {
                                                                    i16 = R.id.ngf;
                                                                    Button button15 = (Button) q5.b.a(viewFindViewById, R.id.ngf);
                                                                    if (button15 != null) {
                                                                        i16 = R.id.orw;
                                                                        Button button16 = (Button) q5.b.a(viewFindViewById, R.id.orw);
                                                                        if (button16 != null) {
                                                                            return new jw2.a(scrollView, button, button2, button3, button4, button5, button6, mMEditText, scrollView, button7, button8, button9, button10, button11, button12, button13, button14, button15, button16);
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
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
