package e5;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public final Class f218597a;

    /* renamed from: b, reason: collision with root package name */
    public final String f218598b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f218599c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f218600d;

    /* renamed from: e, reason: collision with root package name */
    public Executor f218601e;

    /* renamed from: f, reason: collision with root package name */
    public Executor f218602f;

    /* renamed from: g, reason: collision with root package name */
    public i5.e f218603g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f218604h;

    /* renamed from: j, reason: collision with root package name */
    public boolean f218606j;

    /* renamed from: l, reason: collision with root package name */
    public Set f218608l;

    /* renamed from: i, reason: collision with root package name */
    public boolean f218605i = true;

    /* renamed from: k, reason: collision with root package name */
    public final p f218607k = new p();

    public m(Context context, Class cls, String str) {
        this.f218599c = context;
        this.f218597a = cls;
        this.f218598b = str;
    }

    public m a(f5.a... aVarArr) {
        if (this.f218608l == null) {
            this.f218608l = new HashSet();
        }
        for (f5.a aVar : aVarArr) {
            this.f218608l.add(Integer.valueOf(aVar.f225901a));
            this.f218608l.add(Integer.valueOf(aVar.f225902b));
        }
        p pVar = this.f218607k;
        pVar.getClass();
        for (f5.a aVar2 : aVarArr) {
            int i16 = aVar2.f225901a;
            HashMap map = pVar.f218612a;
            TreeMap treeMap = (TreeMap) map.get(Integer.valueOf(i16));
            if (treeMap == null) {
                treeMap = new TreeMap();
                map.put(Integer.valueOf(i16), treeMap);
            }
            int i17 = aVar2.f225902b;
            f5.a aVar3 = (f5.a) treeMap.get(Integer.valueOf(i17));
            if (aVar3 != null) {
                aVar3.toString();
                aVar2.toString();
            }
            treeMap.put(Integer.valueOf(i17), aVar2);
        }
        return this;
    }
}
