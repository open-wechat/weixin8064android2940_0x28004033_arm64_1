package ba1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.appbrand.page.p5;
import java.util.List;

/* loaded from: classes6.dex */
public class c implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f13713a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f13714b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p5 f13715c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f13716d;

    public c(d dVar, List list, Context context, p5 p5Var, String str) {
        this.f13713a = list;
        this.f13714b = context;
        this.f13715c = p5Var;
        this.f13716d = str;
    }

    @Override // ba1.f
    public void a(View view, int i16) {
        ((b) this.f13713a.get(i16)).a(this.f13714b, this.f13715c, this.f13716d);
    }
}
