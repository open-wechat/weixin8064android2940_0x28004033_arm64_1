package y45;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public class d1 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d55.e f429815d;

    public d1(MMEditText mMEditText, d55.e eVar) {
        this.f429815d = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (textView instanceof d55.g) {
            return this.f429815d.a((d55.g) textView, i16, keyEvent);
        }
        return false;
    }
}
