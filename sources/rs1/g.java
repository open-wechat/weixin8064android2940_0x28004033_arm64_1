package rs1;

import android.content.Context;
import com.tencent.mm.ui.widget.dialog.x0;

/* loaded from: classes9.dex */
public class g implements x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f348938a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f348939b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ os1.a f348940c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f348941d;

    public g(int[] iArr, Context context, os1.a aVar, k kVar) {
        this.f348938a = iArr;
        this.f348939b = context;
        this.f348940c = aVar;
        this.f348941d = kVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public void a() {
        this.f348938a[0] = 1;
        l.e(this.f348939b, 6, this.f348940c);
        k kVar = this.f348941d;
        if (kVar != null) {
            kVar.b();
        }
    }
}
