package ni;

import com.tencent.matrix.trace.core.AppMethodBeat;

/* loaded from: classes11.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f311516a;

    /* renamed from: b, reason: collision with root package name */
    public e f311517b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f311518c = false;

    /* renamed from: d, reason: collision with root package name */
    public String f311519d;

    public e(int i16) {
        this.f311516a = i16;
    }

    public void a() {
        this.f311518c = false;
        e eVar = null;
        for (e eVar2 = AppMethodBeat.sIndexRecordHead; eVar2 != null; eVar2 = eVar2.f311517b) {
            if (eVar2 == this) {
                if (eVar != null) {
                    eVar.f311517b = eVar2.f311517b;
                } else {
                    e unused = AppMethodBeat.sIndexRecordHead = eVar2.f311517b;
                }
                eVar2.f311517b = null;
                return;
            }
            eVar = eVar2;
        }
    }

    public String toString() {
        return "index:" + this.f311516a + ",\tisValid:" + this.f311518c + " source:" + this.f311519d;
    }

    public e() {
    }
}
