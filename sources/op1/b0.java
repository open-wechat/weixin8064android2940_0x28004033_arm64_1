package op1;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.c1;
import com.tencent.mm.plugin.component.editor.t1;
import com.tencent.mm.plugin.component.editor.widget.voiceview.VoiceView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class b0 extends l {
    public final LinearLayout A;
    public final LinearLayout B;
    public final VoiceView C;
    public final ImageView D;
    public final TextView E;
    public final TextView F;
    public qp1.n G;
    public final q3 H;

    /* renamed from: z, reason: collision with root package name */
    public final LinearLayout f321293z;

    public b0(View view, vp1.z zVar) {
        super(view, zVar);
        this.H = new a0(this);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.f42512kf3);
        this.f321293z = linearLayout;
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.f42514kf5);
        this.A = linearLayout2;
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.f42513kf4);
        this.B = linearLayout3;
        this.D = (ImageView) view.findViewById(R.id.kf6);
        this.E = (TextView) view.findViewById(R.id.kf8);
        this.F = (TextView) view.findViewById(R.id.kf9);
        VoiceView voiceView = (VoiceView) view.findViewById(R.id.kej);
        this.C = voiceView;
        voiceView.setVoiceHelper(zp1.d.b());
        linearLayout.setVisibility(0);
        linearLayout2.setVisibility(8);
        linearLayout3.setVisibility(0);
        this.f321304f.setVisibility(8);
        this.f321307i.setVisibility(8);
        linearLayout.setOnClickListener(new z(this));
    }

    @Override // op1.a
    public int h() {
        return 4;
    }

    @Override // op1.l, op1.a
    public void i(qp1.a aVar, int i16, int i17) {
        boolean zA;
        qp1.n nVar = (qp1.n) aVar;
        this.G = nVar;
        boolean z16 = nVar.f338714q;
        LinearLayout linearLayout = this.A;
        LinearLayout linearLayout2 = this.B;
        LinearLayout linearLayout3 = this.f321293z;
        if (z16) {
            linearLayout3.setBackgroundResource(0);
            linearLayout2.setVisibility(0);
            linearLayout.setVisibility(8);
            linearLayout3.setPadding(0, 0, 0, 0);
            boolean z17 = aVar.f338704h;
            qp1.n nVar2 = this.G;
            String str = nVar2.f338715r;
            int i18 = nVar2.f338730u;
            int i19 = nVar2.f338731v;
            VoiceView voiceView = this.C;
            voiceView.getClass();
            boolean z18 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            voiceView.f91233n = str;
            voiceView.f91234o = i18;
            voiceView.f91232m = i19;
            if (z17) {
                View view = voiceView.f91231i;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/component/editor/widget/voiceview/VoiceView", "updateInfo", "(Ljava/lang/String;IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/component/editor/widget/voiceview/VoiceView", "updateInfo", "(Ljava/lang/String;IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = voiceView.f91231i;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/component/editor/widget/voiceview/VoiceView", "updateInfo", "(Ljava/lang/String;IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/component/editor/widget/voiceview/VoiceView", "updateInfo", "(Ljava/lang/String;IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (voiceView.f91233n.equals(voiceView.f91235p.f446660e)) {
                double dC = 0.0d;
                if (voiceView.f91235p.c()) {
                    m2.j("MicroMsg.NoteVoiceView", "updateInfo .isPlay()", null);
                    zp1.g gVar = voiceView.f91236q;
                    c1 c1Var = voiceView.f91235p.f446659d;
                    if (c1Var == null) {
                        m2.s("MicroMsg.RecordVoiceHelper", "get now progress error, player is null", null);
                    } else {
                        wk.h hVar = ((vk.j) c1Var).f383660a;
                        if (hVar != null) {
                            dC = hVar.c();
                        }
                    }
                    gVar.d(dC, i19, true);
                } else {
                    c1 c1Var2 = voiceView.f91235p.f446659d;
                    if (c1Var2 == null) {
                        m2.s("MicroMsg.RecordVoiceHelper", "check is pause, but player is null", null);
                        zA = false;
                    } else {
                        zA = ((vk.j) c1Var2).a();
                    }
                    if (zA) {
                        m2.j("MicroMsg.NoteVoiceView", "updateInfo .isPause()", null);
                        zp1.g gVar2 = voiceView.f91236q;
                        c1 c1Var3 = voiceView.f91235p.f446659d;
                        if (c1Var3 == null) {
                            m2.s("MicroMsg.RecordVoiceHelper", "get now progress error, player is null", null);
                        } else {
                            wk.h hVar2 = ((vk.j) c1Var3).f383660a;
                            if (hVar2 != null) {
                                dC = hVar2.c();
                            }
                        }
                        gVar2.d(dC, i19, false);
                    } else {
                        voiceView.f91236q.b(i19);
                    }
                }
            } else {
                voiceView.f91236q.b(i19);
            }
        } else {
            linearLayout3.setBackgroundResource(R.drawable.s_);
            linearLayout3.setPadding(26, 7, 0, 7);
            linearLayout2.setVisibility(8);
            linearLayout.setVisibility(0);
            ImageView imageView = this.D;
            if (imageView.getAnimation() != null) {
                imageView.startAnimation(imageView.getAnimation());
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(500L);
                alphaAnimation.setInterpolator(new LinearInterpolator());
                alphaAnimation.setRepeatCount(-1);
                alphaAnimation.setRepeatMode(2);
                imageView.startAnimation(alphaAnimation);
            }
            boolean zBooleanValue = this.G.f338735w.booleanValue();
            TextView textView = this.F;
            TextView textView2 = this.E;
            if (zBooleanValue) {
                this.H.sendEmptyMessage(4096);
                textView2.setText(R.string.ce6);
                textView.setText(" " + ((String) t1.m(a3.f181960a, this.G.f338729t)).toString());
            } else {
                textView2.setText(R.string.f47162ce5);
                textView.setText(" " + ((String) t1.m(a3.f181960a, (int) t1.j(this.G.f338731v))).toString());
            }
        }
        super.i(aVar, i16, i17);
    }
}
