package f7;

import e7.c;
import e7.e;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public b f226162a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f226163b;

    @Override // e7.c
    public int getDuration() {
        try {
            e7.b bVar = ((e) this.f226163b.get(r0.size() - 1)).f219476a;
            return "continuous".equals(bVar.f219468a) ? bVar.f219469b + bVar.f219470c : bVar.f219469b + 22;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // e7.c
    public int getVersion() {
        this.f226162a.getClass();
        return 1;
    }
}
