package o9;

import android.R;
import android.content.res.TypedArray;
import android.view.View;

/* loaded from: classes6.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f317356d;

    public e(i iVar) {
        this.f317356d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        i iVar = this.f317356d;
        if (iVar.f317360g && iVar.isShowing()) {
            if (!iVar.f317362i) {
                TypedArray typedArrayObtainStyledAttributes = iVar.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                iVar.f317361h = typedArrayObtainStyledAttributes.getBoolean(0, true);
                typedArrayObtainStyledAttributes.recycle();
                iVar.f317362i = true;
            }
            if (iVar.f317361h) {
                iVar.cancel();
            }
        }
    }
}
