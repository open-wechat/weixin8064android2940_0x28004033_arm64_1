package wa2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class c0 {

    /* renamed from: a */
    public final Context f390110a;

    /* renamed from: b */
    public final m0 f390111b;

    /* renamed from: c */
    public final di5.a f390112c;

    /* renamed from: d */
    public final View f390113d;

    /* renamed from: e */
    public final PopupWindow f390114e;

    /* renamed from: f */
    public final ImageView f390115f;

    /* renamed from: g */
    public final View f390116g;

    /* renamed from: h */
    public final View f390117h;

    /* renamed from: i */
    public boolean f390118i;

    /* renamed from: j */
    public boolean f390119j;

    public c0(Context context, m0 pluginAbility, di5.a keyBlock) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(keyBlock, "keyBlock");
        this.f390110a = context;
        this.f390111b = pluginAbility;
        this.f390112c = keyBlock;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ds2, (ViewGroup) null);
        this.f390113d = viewInflate;
        this.f390114e = new PopupWindow(viewInflate, -1, -2, false);
        this.f390115f = (ImageView) viewInflate.findViewById(R.id.rmt);
        this.f390116g = viewInflate.findViewById(R.id.rmu);
        View viewFindViewById = viewInflate.findViewById(R.id.rmv);
        this.f390117h = viewFindViewById;
        viewFindViewById.setOnClickListener(new x(this));
    }
}
