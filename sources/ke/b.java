package ke;

import android.view.inputmethod.InputConnection;

/* loaded from: classes12.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f288558d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar) {
        super(1);
        this.f288558d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        InputConnection inputConnection = (InputConnection) obj;
        d dVar = this.f288558d;
        if (dVar != null) {
            dVar.a(inputConnection);
        }
        return oh5.f0.f319900a;
    }
}
