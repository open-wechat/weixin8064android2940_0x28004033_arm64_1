package tw4;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.VoiceSearchEditText;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class p9 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ VoiceSearchEditText f367758d;

    public p9(VoiceSearchEditText voiceSearchEditText) {
        this.f367758d = voiceSearchEditText;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/VoiceSearchEditText$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        VoiceSearchEditText voiceSearchEditText = this.f367758d;
        if (voiceSearchEditText.getCompoundDrawables()[2] == null) {
            ie0.a.i(false, this, "com/tencent/mm/ui/base/VoiceSearchEditText$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (motionEvent.getAction() != 1) {
            ie0.a.i(true, this, "com/tencent/mm/ui/base/VoiceSearchEditText$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return true;
        }
        voiceSearchEditText.f186134m = true;
        if (voiceSearchEditText.f186131g && voiceSearchEditText.f186132h && voiceSearchEditText.getText().toString().equals("")) {
            if (motionEvent.getX() <= ((voiceSearchEditText.getWidth() - voiceSearchEditText.getPaddingRight()) - voiceSearchEditText.f186128d.getIntrinsicWidth()) - is4.a.b(voiceSearchEditText.f186133i, 25)) {
                voiceSearchEditText.requestFocus();
                if (voiceSearchEditText.getContext() instanceof Activity) {
                    MMActivity.showVKB((Activity) voiceSearchEditText.getContext());
                }
                View.OnClickListener onClickListener = voiceSearchEditText.f186130f;
                if (onClickListener != null) {
                    onClickListener.onClick(null);
                }
            } else if (voiceSearchEditText.f186130f != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceSearchEditText", "user clicked voice button", null);
                if (voiceSearchEditText.getContext() instanceof MMActivity) {
                    ((MMActivity) voiceSearchEditText.getContext()).hideVKB(voiceSearchEditText);
                }
                voiceSearchEditText.f186130f.onClick(voiceSearchEditText);
                ie0.a.i(true, this, "com/tencent/mm/ui/base/VoiceSearchEditText$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return true;
            }
        } else if (voiceSearchEditText.getText().toString().length() <= 0) {
            View.OnClickListener onClickListener2 = voiceSearchEditText.f186130f;
            if (onClickListener2 != null) {
                onClickListener2.onClick(null);
            }
        } else if (motionEvent.getX() > ((voiceSearchEditText.getWidth() - voiceSearchEditText.getPaddingRight()) - voiceSearchEditText.f186129e.getIntrinsicWidth()) - is4.a.b(voiceSearchEditText.f186133i, 25)) {
            voiceSearchEditText.setText("");
            voiceSearchEditText.getClass();
            VoiceSearchEditText.a(voiceSearchEditText);
        } else if (!voiceSearchEditText.isFocused()) {
            voiceSearchEditText.requestFocus();
            if (voiceSearchEditText.getContext() instanceof Activity) {
                MMActivity.showVKB((Activity) voiceSearchEditText.getContext());
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/base/VoiceSearchEditText$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
