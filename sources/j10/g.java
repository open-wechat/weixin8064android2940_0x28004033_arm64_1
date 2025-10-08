package j10;

import android.content.Intent;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f275912d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar) {
        super(0);
        this.f275912d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra;
        i iVar = this.f275912d;
        boolean zHasExtra = iVar.f275914a.hasExtra("Retr_Msg_content_bytes");
        Intent intent = iVar.f275914a;
        if (zHasExtra) {
            byte[] byteArrayExtra = intent.getByteArrayExtra("Retr_Msg_content_bytes");
            stringExtra = byteArrayExtra != null ? new String(byteArrayExtra, wk5.c.f393260a) : null;
        } else {
            stringExtra = intent.getStringExtra("Retr_Msg_content");
        }
        return stringExtra == null ? "" : stringExtra;
    }
}
