package od2;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class s3 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final EditText f318531d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f318532e;

    /* renamed from: f, reason: collision with root package name */
    public final t3 f318533f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(z3 z3Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.dsy);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        EditText editText = (EditText) viewFindViewById;
        this.f318531d = editText;
        View viewFindViewById2 = itemView.findViewById(R.id.f40898dt4);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.f318532e = imageView;
        t3 t3Var = new t3(z3Var, new WeakReference(imageView), 0, 2, null);
        this.f318533f = t3Var;
        editText.addTextChangedListener(t3Var);
    }
}
