package r32;

import android.app.Activity;
import di5.p;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import o32.g;

/* loaded from: classes6.dex */
public class a extends g {

    /* renamed from: s, reason: collision with root package name */
    public final p f341772s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i16, String _title, p pVar) {
        super(Integer.valueOf(i16), _title);
        o.g(_title, "_title");
        this.f341772s = pVar;
    }

    @Override // o32.g
    public void k(int i16) {
        super.k(i16);
        p pVar = this.f341772s;
        if (pVar != null) {
            Object objP = p();
            WeakReference weakReference = this.f316326f;
            pVar.invoke(objP, weakReference != null ? (Activity) weakReference.get() : null);
        }
    }

    public /* synthetic */ a(int i16, String str, p pVar, int i17, i iVar) {
        this(i16, str, (i17 & 4) != 0 ? null : pVar);
    }
}
