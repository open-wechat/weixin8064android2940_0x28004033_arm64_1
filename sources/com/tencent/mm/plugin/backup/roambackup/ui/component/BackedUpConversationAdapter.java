package com.tencent.mm.plugin.backup.roambackup.ui.component;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.q0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.affroam.f;
import gl.d4;
import hh1.i;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph1.j;
import ph1.l;
import ph1.m;
import ph1.u;
import yg1.h;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u001d\u0010\u001eJ \u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u001e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0014J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0017\u0010\u0018R0\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00120\u0019j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0012`\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u001b\u0010\u001c\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/component/BackedUpConversationAdapter;", "Lph1/u;", "", "Lph1/m;", "convList", "Lcom/tencent/wechat/aff/affroam/f;", "convInfo", "Loh5/f0;", "setupData", "Landroid/content/Intent;", "intent", "initAdapter", "Landroid/content/Context;", "ctx", "Lph1/l;", "createSortTypeAdapter", "", d4.COL_USERNAME, "", "getSpannedName", "TAG", "Ljava/lang/String;", "Lyg1/h;", "getContactHelper", "Lyg1/h;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "spannedName", "Ljava/util/HashMap;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class BackedUpConversationAdapter extends u {
    public static final int $stable = 8;
    private final String TAG = "BackedUpConversationAdapter";
    private final h getContactHelper = new h();
    private final HashMap<String, CharSequence> spannedName = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupData(List<m> list, f fVar) {
        list.clear();
        if (fVar == null) {
            m2.s(this.TAG, "conv info is null", null);
            return;
        }
        LinkedList linkedList = fVar.f202433d;
        int size = linkedList.size();
        for (int i16 = 0; i16 < size; i16++) {
            String str = (String) linkedList.get(i16);
            Long l16 = (Long) fVar.f202434e.get(i16);
            o.d(str);
            o.d(l16);
            list.add(new m(str, 0L, l16.longValue(), false, 8, null));
        }
        m2.j(this.TAG, "dataSource convList.size = " + list.size(), null);
    }

    @Override // ph1.u
    public l createSortTypeAdapter(Context ctx) {
        o.g(ctx, "ctx");
        return new ph1.h(ctx, this);
    }

    @Override // ph1.u
    public CharSequence getSpannedName(Context ctx, String username) {
        o.g(ctx, "ctx");
        o.g(username, "username");
        boolean zC = this.getContactHelper.c(username);
        i iVar = i.f261624a;
        if (!zC) {
            this.getContactHelper.b(username, new ph1.i(this, username, ctx));
            return iVar.c(ctx, username);
        }
        CharSequence charSequenceC = this.spannedName.get(username);
        if (charSequenceC == null) {
            charSequenceC = iVar.c(ctx, username);
            this.spannedName.put(username, charSequenceC);
        }
        o.d(charSequenceC);
        return charSequenceC;
    }

    @Override // ph1.u
    public void initAdapter(Intent intent, List<m> convList) throws InterruptedException {
        o.g(intent, "intent");
        o.g(convList, "convList");
        setShowSize(true);
        long longExtra = intent.getLongExtra("packageId", -1L);
        if (longExtra == -1) {
            m2.e(this.TAG, "Fail to get packageId from intent", null);
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        q0.f87256a.l(longExtra, new j(this, convList, countDownLatch));
        countDownLatch.await();
    }
}
