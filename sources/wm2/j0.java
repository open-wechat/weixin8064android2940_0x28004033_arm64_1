package wm2;

import b32.k1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderJumperView;
import com.tencent.mm.ui.MMActivity;
import wq4.vf2;

/* loaded from: classes2.dex */
public final class j0 implements k1 {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f393607d;

    /* renamed from: e, reason: collision with root package name */
    public final FinderJumperView f393608e;

    /* renamed from: f, reason: collision with root package name */
    public String f393609f;

    /* renamed from: g, reason: collision with root package name */
    public String f393610g;

    /* renamed from: h, reason: collision with root package name */
    public vf2 f393611h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.plugin.lite.s f393612i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f393613m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f393614n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f393615o;

    public j0(MMActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f393607d = activity;
        FinderJumperView finderJumperView = (FinderJumperView) activity.findViewById(R.id.f42681l03);
        this.f393608e = finderJumperView;
        this.f393613m = oh5.h.a(new g0(this));
        this.f393614n = oh5.h.a(new i0(this));
        this.f393615o = oh5.h.a(new h0(this));
        String string = activity.getString(R.string.evz);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        finderJumperView.setDefaultTitle(string);
        finderJumperView.setDefaultIconId(R.raw.icons_outlined_music_finder);
        finderJumperView.setFilledIconId(R.raw.icons_filled_music_finder);
        finderJumperView.setOnClickListener(new d0(this));
    }
}
