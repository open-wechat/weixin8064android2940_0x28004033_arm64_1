package com.tencent.mm.modelstat;

import android.os.Looper;
import com.tencent.mm.autogen.events.SendMsgSuccessEvent;
import com.tencent.mm.plugin.report.kvdata.IMBehavior;
import com.tencent.mm.plugin.report.kvdata.IMBehaviorChattingOP;
import com.tencent.mm.plugin.report.kvdata.IMBehaviorMsgOP;
import com.tencent.mm.plugin.report.kvdata.log_13835;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import rg0.j1;

/* loaded from: classes7.dex */
public class h {

    /* renamed from: f */
    public static final h f67379f = new h();

    /* renamed from: a */
    public log_13835 f67380a;

    /* renamed from: b */
    public final Object f67381b = new Object();

    /* renamed from: c */
    public int f67382c;

    /* renamed from: d */
    public int f67383d;

    /* renamed from: e */
    public boolean f67384e;

    public h() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<SendMsgSuccessEvent> iListener = new IListener<SendMsgSuccessEvent>(b0Var) { // from class: com.tencent.mm.modelstat.ChattingOperationUitl$1
            {
                this.__eventId = -1168836192;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SendMsgSuccessEvent sendMsgSuccessEvent = (SendMsgSuccessEvent) iEvent;
                if (!(sendMsgSuccessEvent instanceof SendMsgSuccessEvent)) {
                    return false;
                }
                this.f67335d.f(sendMsgSuccessEvent.f52097g.f213874a);
                return false;
            }
        };
        this.f67382c = 1;
        this.f67383d = 1;
        this.f67384e = false;
        iListener.alive();
    }

    public final boolean a(String str) throws IllegalAccessException, IllegalArgumentException {
        String str2;
        if (x8.K0(str)) {
            ((rd5.t0) rd5.t0.f344539d).h(new c(this, c4.b(true)), "ChattingOperationUtil.check");
            return false;
        }
        log_13835 log_13835Var = this.f67380a;
        if (log_13835Var != null && (str2 = log_13835Var.currChatName_) != null && !str2.equals(str)) {
            d();
        }
        if (this.f67380a == null) {
            log_13835 log_13835Var2 = new log_13835();
            this.f67380a = log_13835Var2;
            log_13835Var2.currChatName_ = str;
        }
        return true;
    }

    public boolean b() {
        if (!this.f67384e) {
            this.f67384e = true;
            if (j1.a()) {
                com.tencent.mm.storage.c cVarG0 = com.tencent.mm.model.newabtest.a0.da().G0("100148");
                if (cVarG0.isValid()) {
                    this.f67382c = x8.O((String) cVarG0.y0().get("needUploadData"), 1);
                }
                com.tencent.mm.storage.c cVarG02 = com.tencent.mm.model.newabtest.a0.da().G0("100149");
                if (cVarG02.isValid()) {
                    this.f67383d = x8.O((String) cVarG02.y0().get("needUploadData"), 1);
                }
            } else {
                m2.s("MicroMsg.ChattingOperationUitl", "account has not ready", null);
            }
        }
        return (this.f67382c == 0 && this.f67383d == 0) ? false : true;
    }

    public final void c(i8 i8Var, g gVar, int i16) {
        if (i8Var == null || !a(i8Var.V0())) {
            return;
        }
        IMBehavior iMBehavior = new IMBehavior();
        iMBehavior.opType = 2;
        IMBehaviorMsgOP iMBehaviorMsgOP = new IMBehaviorMsgOP();
        iMBehavior.msgOp = iMBehaviorMsgOP;
        iMBehaviorMsgOP.msgType = i8Var.getType() & 65535;
        if (i8Var.n2()) {
            iMBehavior.msgOp.appMsgInnerType = i16;
        }
        IMBehaviorMsgOP iMBehaviorMsgOP2 = iMBehavior.msgOp;
        iMBehaviorMsgOP2.msgOpType = gVar.f67372d;
        iMBehaviorMsgOP2.count = 1;
        synchronized (this.f67381b) {
            if (iMBehavior.opType == f.OP_Chatting.f67361d) {
                this.f67380a.oplist_.add(iMBehavior);
                return;
            }
            Iterator<IMBehavior> it = this.f67380a.oplist_.iterator();
            while (it.hasNext()) {
                IMBehavior next = it.next();
                if (next.opType == f.OP_Msg.f67361d) {
                    IMBehaviorMsgOP iMBehaviorMsgOP3 = next.msgOp;
                    IMBehaviorMsgOP iMBehaviorMsgOP4 = iMBehavior.msgOp;
                    if (iMBehaviorMsgOP3.msgOpType == iMBehaviorMsgOP4.msgOpType && iMBehaviorMsgOP3.msgType == iMBehaviorMsgOP4.msgType && iMBehaviorMsgOP3.appMsgInnerType == iMBehaviorMsgOP4.appMsgInnerType) {
                        iMBehaviorMsgOP3.count++;
                        return;
                    }
                }
            }
            this.f67380a.oplist_.add(iMBehavior);
        }
    }

    public void d() throws IllegalAccessException, IllegalArgumentException {
        boolean z16;
        String str;
        String str2;
        if (b()) {
            synchronized (this.f67381b) {
                log_13835 log_13835Var = this.f67380a;
                z16 = (log_13835Var == null || log_13835Var.oplist_.isEmpty()) ? false : true;
            }
            if (z16) {
                if (this.f67383d != 0) {
                    m2.j("MicroMsg.ChattingOperationUitl", "report imOperation(13835)", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.H(13835, this.f67380a, false, false);
                }
                if (this.f67382c != 0) {
                    if (this.f67380a == null) {
                        str = "";
                    } else {
                        String string = ",";
                        LinkedList linkedList = new LinkedList();
                        synchronized (this.f67381b) {
                            linkedList.addAll(this.f67380a.oplist_);
                        }
                        Iterator it = linkedList.iterator();
                        boolean z17 = true;
                        while (it.hasNext()) {
                            IMBehavior iMBehavior = (IMBehavior) it.next();
                            if (!z17) {
                                string = string + "|";
                            }
                            String str3 = string + iMBehavior.opType + "#";
                            if (iMBehavior.opType == 1) {
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append(str3);
                                IMBehaviorChattingOP iMBehaviorChattingOP = iMBehavior.chattingOp;
                                if (iMBehaviorChattingOP.changeUnread != 0) {
                                    str2 = "changeUnread=" + iMBehaviorChattingOP.changeUnread;
                                } else {
                                    str2 = "";
                                }
                                if (iMBehaviorChattingOP.changeTop != 0) {
                                    str2 = str2 + "changeTop=" + iMBehaviorChattingOP.changeTop;
                                }
                                if (iMBehaviorChattingOP.changeNotifyStatus != 0) {
                                    str2 = str2 + "changeNotifyStatus=" + iMBehaviorChattingOP.changeNotifyStatus;
                                }
                                if (iMBehaviorChattingOP.changeSaveAddress != 0) {
                                    str2 = str2 + "changeSaveAddress=" + iMBehaviorChattingOP.changeSaveAddress;
                                }
                                if (iMBehaviorChattingOP.expose != 0) {
                                    str2 = str2 + "expose=" + iMBehaviorChattingOP.expose;
                                }
                                sb6.append(str2);
                                string = sb6.toString();
                            } else {
                                StringBuilder sb7 = new StringBuilder();
                                sb7.append(str3);
                                IMBehaviorMsgOP iMBehaviorMsgOP = iMBehavior.msgOp;
                                int i16 = iMBehaviorMsgOP.msgType;
                                sb7.append(i16 == 49 ? String.format(Locale.US, "msgType=%d&msgOpType=%d&appMsgInnerType=%d&count=%d", Integer.valueOf(i16), Integer.valueOf(iMBehaviorMsgOP.msgOpType), Integer.valueOf(iMBehaviorMsgOP.appMsgInnerType), Integer.valueOf(iMBehaviorMsgOP.count)) : String.format(Locale.US, "msgType=%d&msgOpType=%d&count=%d", Integer.valueOf(i16), Integer.valueOf(iMBehaviorMsgOP.msgOpType), Integer.valueOf(iMBehaviorMsgOP.count)));
                                string = sb7.toString();
                            }
                            z17 = false;
                        }
                        str = string + "," + this.f67380a.currChatName_;
                    }
                    m2.j("MicroMsg.ChattingOperationUitl", "report imOperation(13748) reportStr:%s", str);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(13748, str);
                }
            }
            this.f67380a = null;
        }
    }

    public void e(i8 i8Var, int i16) {
        new q3(Looper.getMainLooper()).post(new d(this, i8Var, i16));
    }

    public void f(i8 i8Var) {
        new q3(Looper.getMainLooper()).post(new e(this, i8Var));
    }

    public void g(boolean z16, String str, boolean z17) throws IllegalAccessException, IllegalArgumentException {
        if (b()) {
            IMBehavior iMBehavior = new IMBehavior();
            iMBehavior.opType = 1;
            IMBehaviorChattingOP iMBehaviorChattingOP = new IMBehaviorChattingOP();
            iMBehavior.chattingOp = iMBehaviorChattingOP;
            iMBehaviorChattingOP.changeUnread = z17 ? 1 : 2;
            if (z16) {
                d();
            }
            if (a(str)) {
                synchronized (this.f67381b) {
                    this.f67380a.oplist_.add(iMBehavior);
                }
                if (z16) {
                    d();
                }
            }
        }
    }
}
