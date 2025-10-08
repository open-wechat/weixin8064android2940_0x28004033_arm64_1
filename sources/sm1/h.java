package sm1;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f357350d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f357351e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, int i16) {
        super(0);
        this.f357350d = context;
        this.f357351e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f357350d;
        TextView textView = new TextView(context);
        textView.setGravity(17);
        int i16 = this.f357351e;
        if (i16 == 1 || i16 == 5) {
            textView.setTextColor(is4.a.d(context, R.color.FG_1));
        } else {
            textView.setTextColor(-1);
        }
        return textView;
    }
}
