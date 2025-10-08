package cu0;

/* loaded from: classes7.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ht4.i0 f206017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f206018e;

    public c(g gVar, ht4.i0 i0Var) {
        this.f206018e = gVar;
        this.f206017d = i0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ht4.i0 i0Var = this.f206017d;
        i0Var.i("BizChatConversation", "CREATE INDEX IF NOT EXISTS BizChatConv_bizChatIdIndex ON BizChatConversation ( bizChatId )");
        i0Var.i("BizChatConversation", "CREATE INDEX IF NOT EXISTS BizChatConv_brandUserNameIndex ON BizChatConversation ( brandUserName )");
        i0Var.i("BizChatConversation", "CREATE INDEX IF NOT EXISTS unreadCountIndex ON BizChatConversation ( unReadCount )");
    }
}
