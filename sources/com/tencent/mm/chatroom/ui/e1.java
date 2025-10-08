package com.tencent.mm.chatroom.ui;

/* loaded from: classes7.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f61209d;

    public e1(f1 f1Var, String str) {
        this.f61209d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        f2VarA.getClass();
        StringBuilder sb6 = new StringBuilder("update chatroom set modifytime = ");
        sb6.append(jCurrentTimeMillis);
        sb6.append(" where chatroomname = '");
        String str = this.f61209d;
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("'");
        f2VarA.f183386d.i("chatroom", sb6.toString());
    }

    public String toString() {
        return super.toString() + "|getContactCallBack";
    }
}
