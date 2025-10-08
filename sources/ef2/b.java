package ef2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.happybubble.BubbleLayout;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class b extends l55.e {

    /* renamed from: r, reason: collision with root package name */
    public final View.OnClickListener f220858r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, View.OnClickListener onClickListener) {
        super(context);
        o.g(context, "context");
        o.g(onClickListener, "onClickListener");
        this.f220858r = onClickListener;
        l55.d[] dVarArr = {l55.d.BOTTOM};
        l55.d dVar = dVarArr[0];
        if (dVar != null) {
            this.f296082h = dVar;
        } else {
            this.f296083i = dVarArr;
        }
        BubbleLayout bubbleLayout = new BubbleLayout(context, null);
        bubbleLayout.setBubbleColor(context.getResources().getColor(R.color.f35340k));
        bubbleLayout.setBubblePadding(0);
        bubbleLayout.setBubbleRadius(is4.a.b(context, 8));
        bubbleLayout.setShadowColor(0);
        bubbleLayout.setLookWidth(is4.a.b(context, 0));
        bubbleLayout.setLookLength(is4.a.b(context, 0));
        bubbleLayout.setOnClickListener(new a(this));
        this.f296078d = bubbleLayout;
        this.f296084m = true;
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        if (getWindow() != null) {
            getWindow().clearFlags(2);
        }
        this.f296079e = LayoutInflater.from(context).inflate(R.layout.dtp, (ViewGroup) null);
    }
}
