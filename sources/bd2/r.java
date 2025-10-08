package bd2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import d05.z;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import oh5.f0;
import ph5.n0;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashSet f14500d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f14501e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f14502f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f14503g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(HashSet hashSet, u uVar, v vVar, ArrayList arrayList) {
        super(0);
        this.f14500d = hashSet;
        this.f14501e = uVar;
        this.f14502f = vVar;
        this.f14503g = arrayList;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet hashSet = this.f14500d;
        Iterator it = hashSet.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            u uVar = this.f14501e;
            if (!zHasNext) {
                uVar.f14518i.clear();
                uVar.f14518i.addAll(hashSet);
                return f0.f319900a;
            }
            int iIntValue = ((Number) it.next()).intValue();
            if (!uVar.f14518i.contains(Integer.valueOf(iIntValue))) {
                Activity context = this.f14502f.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                z zVar = z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((v) zVar.a((AppCompatActivity) context).a(v.class)).f14525i.d(iIntValue, (a) n0.Y(this.f14503g, iIntValue), 2);
            }
        }
    }
}
