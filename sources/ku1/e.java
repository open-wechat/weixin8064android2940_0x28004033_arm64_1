package ku1;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import wq4.af0;

/* loaded from: classes10.dex */
public final class e extends h3 {

    /* renamed from: d */
    public final View f294063d;

    /* renamed from: e */
    public final a f294064e;

    /* renamed from: f */
    public final ImageView f294065f;

    /* renamed from: g */
    public af0 f294066g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(View itemView, a aVar) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f294063d = itemView;
        this.f294064e = aVar;
        this.f294065f = (ImageView) itemView.findViewById(R.id.dav);
        itemView.setOnClickListener(new d(this));
    }
}
