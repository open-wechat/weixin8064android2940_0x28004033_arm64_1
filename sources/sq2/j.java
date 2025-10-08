package sq2;

import android.content.Context;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.Map;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.q;
import n00.o;
import oh5.f0;

/* loaded from: classes2.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f357963d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f357964e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f357965f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderItem f357966g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f357967h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, Map map, h0 h0Var, FinderItem finderItem, String str) {
        super(0);
        this.f357963d = context;
        this.f357964e = map;
        this.f357965f = h0Var;
        this.f357966g = finderItem;
        this.f357967h = str;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = (o) n0.c(o.class);
        Context context = this.f357963d;
        Map map = this.f357964e;
        Bundle bundle = (Bundle) this.f357965f.f292782d;
        FinderItem finderItem = this.f357966g;
        ((qq2.h0) oVar).Pa(context, map, false, bundle, finderItem != null ? finderItem.getFeedObject() : null, this.f357967h);
        return f0.f319900a;
    }
}
