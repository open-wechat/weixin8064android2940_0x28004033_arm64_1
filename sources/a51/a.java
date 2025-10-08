package a51;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes7.dex */
public final class a implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ts4.a f1209e;

    public a(int i16, ts4.a aVar) {
        this.f1208d = i16;
        this.f1209e = aVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (this.f1208d == i16) {
            this.f1209e.b();
        }
    }
}
