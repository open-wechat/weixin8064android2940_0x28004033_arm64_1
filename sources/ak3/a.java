package ak3;

import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a0;
import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class a extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f4098d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(di5.a aVar) {
        super(2);
        this.f4098d = aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        di5.a aVar;
        int iIntValue = ((Number) obj).intValue();
        ((Boolean) obj2).booleanValue();
        int i16 = a0.f146897a;
        if (iIntValue == 2 && (aVar = this.f4098d) != null) {
            aVar.invoke();
        }
        return f0.f319900a;
    }
}
