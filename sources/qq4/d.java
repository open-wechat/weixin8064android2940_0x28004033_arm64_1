package qq4;

import android.view.animation.Animation;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.view.footer.SelectColorBar;

/* loaded from: classes13.dex */
public class d implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f339109a;

    public d(n nVar) {
        this.f339109a = nVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        n nVar = this.f339109a;
        EditText editText = (EditText) nVar.f339129a.getTextEditView().findViewById(R.id.o4a);
        editText.requestFocus();
        editText.setSelection(editText.length());
        nVar.f339129a.getSelectedFeatureListener().c(true);
        ((SelectColorBar) nVar.f339129a.findViewById(R.id.mii)).setSelectColor(editText.getCurrentTextColor());
        nVar.f339129a.getActionBar().post(new c(this));
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
