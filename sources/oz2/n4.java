package oz2;

import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public final class n4 implements com.tencent.mm.ui.contact.item.b {

    /* renamed from: a, reason: collision with root package name */
    public MMEditText f323379a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f323380b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f323381c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u4 f323382d;

    public n4(u4 u4Var) {
        this.f323382d = u4Var;
    }

    public final MMEditText a() {
        MMEditText mMEditText = this.f323379a;
        if (mMEditText != null) {
            return mMEditText;
        }
        kotlin.jvm.internal.o.o("editText");
        throw null;
    }

    public final TextView b() {
        TextView textView = this.f323381c;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("mErrorMsgTextView");
        throw null;
    }
}
