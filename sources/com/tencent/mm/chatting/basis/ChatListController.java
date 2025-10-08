package com.tencent.mm.chatting.basis;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import c75.s;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pb3.n0;
import pb3.t0;
import ph5.c0;
import ph5.d0;
import qb3.e;
import xm.b;
import xm.c;
import xm.d;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\b\"\u0010#J\u0014\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003J*\u0010\u000b\u001a\u00020\u00052\"\u0010\n\u001a\u001e\u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b0\u0007J\u0014\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\r\u001a\u00020\fH\u0016R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00148\u0006\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u001b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001e\u0010\u001fR*\u0010 \u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\b \u0010!\u00a8\u0006$"}, d2 = {"Lcom/tencent/mm/chatting/basis/ChatListController;", "DataType", "Lc75/s;", "", "msgItemData", "Loh5/f0;", "bindMsg", "Ljava/lang/Class;", "Lxm/b;", "Lxm/c;", "clazz", "bindItemTypeHelper", "", "type", "getItemConvert", "Landroidx/appcompat/app/AppCompatActivity;", "context", "Landroidx/appcompat/app/AppCompatActivity;", "getContext", "()Landroidx/appcompat/app/AppCompatActivity;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Lcom/tencent/mm/plugin/mvvmlist/MvvmList;", "Lxm/d;", "mvvmList", "Lcom/tencent/mm/plugin/mvvmlist/MvvmList;", "Lpb3/t0;", "mvvmRecyclerAdapter", "Lpb3/t0;", "config", "Lxm/b;", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Landroidx/recyclerview/widget/RecyclerView;)V", "common-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ChatListController<DataType> implements s {
    private b config;
    private final AppCompatActivity context;
    private MvvmList<d> mvvmList;
    private t0 mvvmRecyclerAdapter;
    private final RecyclerView recyclerView;

    public ChatListController(AppCompatActivity context, RecyclerView recyclerView) {
        o.g(context, "context");
        o.g(recyclerView, "recyclerView");
        this.context = context;
        this.recyclerView = recyclerView;
        recyclerView.setLayoutManager(new WxLinearLayoutManager(context));
        MvvmList<d> mvvmList = new MvvmList<>(new e(), new n0(), context, null, null, 24, null);
        t0 t0Var = new t0(mvvmList, this, false);
        this.mvvmRecyclerAdapter = t0Var;
        recyclerView.setAdapter(t0Var);
        this.mvvmList = mvvmList;
    }

    public final void bindItemTypeHelper(Class<? extends b> clazz) {
        o.g(clazz, "clazz");
        b bVarNewInstance = clazz.newInstance();
        o.f(bVarNewInstance, "newInstance(...)");
        this.config = bVarNewInstance;
    }

    public final void bindMsg(List<? extends DataType> msgItemData) {
        o.g(msgItemData, "msgItemData");
        MvvmList<d> mvvmList = this.mvvmList;
        if (mvvmList != null) {
            ArrayList arrayList = new ArrayList(d0.q(msgItemData, 10));
            int i16 = 0;
            for (Object obj : msgItemData) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    c0.p();
                    throw null;
                }
                b bVar = this.config;
                if (bVar == null) {
                    o.o("config");
                    throw null;
                }
                arrayList.add(new d(i16, obj, bVar));
                i16 = i17;
            }
            MvvmList.v(mvvmList, arrayList, false, 2, null);
        }
    }

    public final AppCompatActivity getContext() {
        return this.context;
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    @Override // c75.s
    public c getItemConvert(int type) {
        b bVar = this.config;
        if (bVar == null) {
            o.o("config");
            throw null;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) bVar.f424773a;
        Class cls = (Class) linkedHashMap.get(Integer.valueOf(type));
        if (cls == null) {
            Object obj = linkedHashMap.get(Integer.valueOf(("_1_0").hashCode()));
            o.d(obj);
            cls = (Class) obj;
        }
        return (c) cls.newInstance();
    }
}
