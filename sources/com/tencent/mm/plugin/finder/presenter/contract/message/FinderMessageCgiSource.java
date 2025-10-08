package com.tencent.mm.plugin.finder.presenter.contract.message;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl2.x;
import dl2.y;
import gl.dd;
import hi2.a;
import hi2.c;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.n0;
import ph5.z;
import qp2.j;
import sf2.g;
import wq4.c31;
import wq4.i86;
import wq4.p82;
import wq4.w82;
import wq4.x94;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/message/FinderMessageCgiSource;", "Lhi2/c;", "Lsf2/g;", "Lzo/a;", "Lwq4/c31;", "Companion", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMessageCgiSource extends c {

    /* renamed from: e, reason: collision with root package name */
    public final int f116345e;

    /* renamed from: f, reason: collision with root package name */
    public final int f116346f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f116347g;

    /* renamed from: h, reason: collision with root package name */
    public final String f116348h;

    /* renamed from: i, reason: collision with root package name */
    public final int f116349i;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/message/FinderMessageCgiSource$Companion;", "", "()V", "TAG", "", "plugin-finder_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    static {
        new Companion(null);
    }

    public FinderMessageCgiSource(int i16, int i17, int[] messageTypes, String username, int i18) {
        o.g(messageTypes, "messageTypes");
        o.g(username, "username");
        this.f116345e = i16;
        this.f116346f = i17;
        this.f116347g = messageTypes;
        this.f116348h = username;
        this.f116349i = i18;
    }

    @Override // hi2.c
    public a e(int i16, int i17, String errorMsg) {
        o.g(errorMsg, "errorMsg");
        FinderMessageLoaderData finderMessageLoaderData = new FinderMessageLoaderData(new ArrayList(), false);
        finderMessageLoaderData.f261749g = i17;
        finderMessageLoaderData.f261748f = i16;
        finderMessageLoaderData.f261750h = errorMsg;
        return finderMessageLoaderData;
    }

    @Override // hi2.c
    public a f(f fVar) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Object objPrevious;
        int i16;
        c31 resp = (c31) fVar;
        o.g(resp, "resp");
        LinkedList linkedList = new LinkedList();
        w82 w82Var = (w82) resp.getCustom(1);
        x xVar = y.f214881a;
        boolean z16 = false;
        if (w82Var != null) {
            m2.j("Finder.MessageCgiSource", "GetMentionList size " + w82Var.getList(0).size(), null);
            LinkedList list = w82Var.getList(0);
            o.f(list, "getMentions(...)");
            list.isEmpty();
            LinkedList list2 = w82Var.getList(0);
            o.f(list2, "getMentions(...)");
            Iterator it = list2.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                i16 = this.f116345e;
                if (!zHasNext) {
                    break;
                }
                p82 p82Var = (p82) it.next();
                o.d(p82Var);
                linkedList.add(xVar.k(i16, p82Var, this.f116348h));
            }
            if (zo.y.f446449t.b()) {
                i(resp.getByteString(4));
            } else {
                LinkedList list3 = w82Var.getList(0);
                o.f(list3, "getMentions(...)");
                list3.isEmpty();
                LinkedList<p82> list4 = w82Var.getList(0);
                o.f(list4, "getMentions(...)");
                for (p82 p82Var2 : list4) {
                    if (p82Var2.getInteger(2) == 10 && !x8.K0(p82Var2.getString(25))) {
                        m2.j("Finder.MessageCgiSource", "MENTION_TYPE_FOLLOW_APPLICATION APPROVED, clean db, username:" + p82Var2.getString(18) + ", clientMsgId:" + p82Var2.getString(25) + " scene:" + i16, null);
                        String string = p82Var2.getString(25);
                        if (string == null) {
                            string = "";
                        }
                        xVar.i(string, i16);
                    }
                }
                if (!linkedList.isEmpty()) {
                    xVar.h(linkedList, i16);
                }
                i(resp.getByteString(2));
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (z.D(this.f116347g, ((dd) obj).field_type)) {
                arrayList.add(obj);
            }
        }
        dd ddVar = (dd) n0.i0(arrayList);
        long j16 = ddVar != null ? ddVar.field_id : -1L;
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            g gVarJ = xVar.j((dd) it5.next());
            if (gVarJ != null) {
                arrayList2.add(gVarJ);
            }
        }
        x94 x94Var = (x94) resp.getCustom(5);
        if (x94Var != null) {
            ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                if (((g) objPrevious).f355358d.field_svrMentionId > x94Var.getLong(0)) {
                    break;
                }
            }
            g gVar = (g) objPrevious;
            if (gVar != null) {
                gVar.f355359e = true;
                gVar.f355360f = x94Var.getInteger(1) == 1;
            }
        }
        StringBuilder sb6 = new StringBuilder("load:");
        sb6.append(arrayList2.size());
        sb6.append(" unreadMentionId:");
        sb6.append(j16);
        sb6.append(" lastReadInfo: ");
        sb6.append(x94Var != null ? Long.valueOf(x94Var.getLong(0)) : null);
        sb6.append(" folded: ");
        if (x94Var != null && x94Var.getInteger(1) == 1) {
            z16 = true;
        }
        sb6.append(z16);
        m2.j("Finder.MessageCgiSource", sb6.toString(), null);
        FinderMessageLoaderData finderMessageLoaderData = new FinderMessageLoaderData(arrayList2, true);
        finderMessageLoaderData.f116357k = j16;
        finderMessageLoaderData.f116358l = x94Var;
        finderMessageLoaderData.f116359m = (i86) resp.getCustom(3);
        return finderMessageLoaderData;
    }

    @Override // hi2.c, hi2.a0, iq1.m
    /* renamed from: getKey */
    public hi2.z getF116354h() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f116345e);
        sb6.append('-');
        sb6.append(this.f116346f);
        sb6.append('-');
        sb6.append(this.f116349i);
        return new hi2.z(sb6.toString());
    }

    @Override // hi2.c
    public j h() {
        return new zo.a(this.f116345e, this.f116346f, this.f116348h, false);
    }

    public final void i(com.tencent.mm.protobuf.g gVar) {
        if (gVar != null) {
            zo.x xVar = zo.y.f446449t;
            xVar.g(this.f116345e, this.f116346f, gVar.g(), this.f116348h, xVar.b());
        }
        if (gVar != null && gVar.f181696a.length == 0) {
            int iA = zo.y.f446449t.a(this.f116345e);
            if (iA == 2) {
                int i16 = this.f116346f;
                if (i16 == 1) {
                    ql3.f.INSTANCE.idkeyStat(1279L, 50L, 1L, false);
                } else if (i16 == 2) {
                    ql3.f.INSTANCE.idkeyStat(1279L, 51L, 1L, false);
                }
            } else if (iA == 1) {
                ql3.f.INSTANCE.idkeyStat(1279L, 52L, 1L, false);
            }
        }
        StringBuilder sb6 = new StringBuilder("lastBuf ");
        sb6.append(gVar != null ? Integer.valueOf(gVar.f181696a.length) : "null");
        m2.j("Finder.MessageCgiSource", sb6.toString(), null);
    }
}
