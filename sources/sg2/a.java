package sg2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import di5.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONException;
import sf2.j5;

/* loaded from: classes3.dex */
public final class a extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f355994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f355995e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j5 f355996f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f355997g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f355998h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f355999i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f356000m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f356001n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Bundle f356002o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ j5 f356003p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ ih2.a f356004q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ long f356005r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ List f356006s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar, int i16, j5 j5Var, ArrayList arrayList, View view, String str, String str2, int i17, Bundle bundle, j5 j5Var2, ih2.a aVar, long j16, List list) {
        super(2);
        this.f355994d = eVar;
        this.f355995e = i16;
        this.f355996f = j5Var;
        this.f355997g = arrayList;
        this.f355998h = view;
        this.f355999i = str;
        this.f356000m = str2;
        this.f356001n = i17;
        this.f356002o = bundle;
        this.f356003p = j5Var2;
        this.f356004q = aVar;
        this.f356005r = j16;
        this.f356006s = list;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intent intent = (Intent) obj2;
        e eVar = this.f355994d;
        int i16 = this.f355995e;
        j5 j5Var = this.f355996f;
        ArrayList arrayList = this.f355997g;
        View view = this.f355998h;
        String str = this.f355999i;
        String str2 = this.f356000m;
        int i17 = this.f356001n;
        Bundle bundle = this.f356002o;
        j5 j5Var2 = this.f356003p;
        ih2.a aVar = this.f356004q;
        long j16 = this.f356005r;
        if (intent == null) {
            intent = new Intent();
        }
        e.b(eVar, i16, j5Var, arrayList, view, str, str2, zBooleanValue, i17, bundle, j5Var2, 0L, aVar, j16, intent, this.f356006s, 1024, null);
        return f0.f319900a;
    }
}
