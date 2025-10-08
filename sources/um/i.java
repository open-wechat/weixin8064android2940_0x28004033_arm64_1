package um;

import com.tencent.mm.autogen.mmdata.rpt.ChatSpecialAttentionLogStruct;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f374189d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m mVar) {
        super(0);
        this.f374189d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        ChatSpecialAttentionLogStruct chatSpecialAttentionLogStruct = new ChatSpecialAttentionLogStruct();
        chatSpecialAttentionLogStruct.f52944d = 1;
        chatSpecialAttentionLogStruct.f52945e = chatSpecialAttentionLogStruct.b("roomUsername", this.f374189d.Q3(), true);
        chatSpecialAttentionLogStruct.k();
        return Boolean.TRUE;
    }
}
