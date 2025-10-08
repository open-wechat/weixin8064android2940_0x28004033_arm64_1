package lb2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import xd2.z;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ View f297363d;

    /* renamed from: e */
    public final /* synthetic */ k f297364e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(View view, k kVar) {
        super(0);
        this.f297363d = view;
        this.f297364e = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f297363d;
        TextView textView = new TextView(view.getContext());
        z zVar = this.f297364e.f297367h;
        textView.setText(zVar != null ? zVar.f422787d : null);
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(view.getContext().getResources().getColor(R.color.u4));
        textView.setGravity(17);
        textView.setPadding(0, textView.getResources().getDimensionPixelSize(R.dimen.cn), 0, textView.getResources().getDimensionPixelSize(R.dimen.cn));
        return textView;
    }
}
