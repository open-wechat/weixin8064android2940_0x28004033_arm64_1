package r55;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.kk;

/* loaded from: classes7.dex */
public class m {

    /* renamed from: a */
    public final View f342627a;

    /* renamed from: b */
    public final r f342628b;

    /* renamed from: c */
    public final View.OnClickListener f342629c;

    /* renamed from: d */
    public final View.OnTouchListener f342630d;

    /* renamed from: e */
    public final o55.r f342631e;

    /* renamed from: f */
    public int f342632f = R.color.j6;

    /* renamed from: g */
    public int f342633g = R.color.a3y;

    /* renamed from: h */
    public int f342634h = 0;

    /* renamed from: i */
    public int f342635i = 0;

    /* renamed from: j */
    public int f342636j = 0;

    public m(View view, o55.r rVar, r rVar2, View.OnClickListener onClickListener, View.OnTouchListener onTouchListener) {
        this.f342627a = view;
        this.f342631e = rVar;
        this.f342628b = rVar2;
        this.f342629c = onClickListener;
        this.f342630d = onTouchListener;
    }

    public m a(int i16) {
        kk.a("SelectableTextHelper", "setLeftPadding:%s", Integer.valueOf(i16));
        this.f342635i = i16;
        return this;
    }
}
