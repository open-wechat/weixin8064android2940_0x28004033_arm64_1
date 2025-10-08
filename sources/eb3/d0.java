package eb3;

import com.tencent.mm.plugin.mv.ui.free.MusicMvFreeMakerPreviewUI;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;
import ph5.n0;
import wq4.f72;
import wq4.k72;
import wq4.lh4;

/* loaded from: classes9.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvFreeMakerPreviewUI f220078d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r3 f220079e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(MusicMvFreeMakerPreviewUI musicMvFreeMakerPreviewUI, r3 r3Var) {
        super(0);
        this.f220078d = musicMvFreeMakerPreviewUI;
        this.f220079e = r3Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object next;
        FinderObjectDesc objectDesc;
        f72 mvInfo;
        LinkedList list;
        FinderObjectDesc objectDesc2;
        f72 mvInfo2;
        MusicMvFreeMakerPreviewUI musicMvFreeMakerPreviewUI = this.f220078d;
        lh4 lh4Var = musicMvFreeMakerPreviewUI.f142079f;
        FinderObject finderObject = (FinderObject) lh4Var.getCustom(0);
        LinkedList<k72> list2 = (finderObject == null || (objectDesc2 = finderObject.getObjectDesc()) == null || (mvInfo2 = objectDesc2.getMvInfo()) == null) ? null : mvInfo2.getList(5);
        if (list2 == null || list2.isEmpty()) {
            m2.s("MicroMsg.MusicMvFreeMakerPreviewUI", "null or empty track list: " + list2, null);
            musicMvFreeMakerPreviewUI.finish();
        } else {
            for (k72 k72Var : list2) {
                LinkedList list3 = lh4Var.getList(1);
                kotlin.jvm.internal.o.f(list3, "getRefObjectList(...)");
                Iterator it = list3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    FinderObject finderObject2 = (FinderObject) next;
                    if (k72Var.getLong(2) != 0 ? k72Var.getLong(2) == finderObject2.getId() : kotlin.jvm.internal.o.b(k72Var.getString(3), finderObject2.getObjectNonceId())) {
                        break;
                    }
                }
                FinderObject finderObject3 = (FinderObject) next;
                k72 k72Var2 = (finderObject3 == null || (objectDesc = finderObject3.getObjectDesc()) == null || (mvInfo = objectDesc.getMvInfo()) == null || (list = mvInfo.getList(5)) == null) ? null : (k72) n0.X(list);
                if (k72Var2 != null) {
                    k72Var2.set(0, Long.valueOf(k72Var.getLong(0)));
                    k72Var2.set(1, Integer.valueOf(k72Var.getInteger(1)));
                    k72Var2.set(4, Long.valueOf(k72Var.getLong(4)));
                    k72Var2.set(10, k72Var.getString(10));
                }
            }
            Iterator it5 = list2.iterator();
            kotlin.jvm.internal.o.f(it5, "iterator(...)");
            while (it5.hasNext()) {
                if (((k72) it5.next()).getInteger(1) <= 0) {
                    it5.remove();
                }
            }
        }
        c0 c0Var = new c0(this.f220079e, musicMvFreeMakerPreviewUI);
        lh4 lh4Var2 = musicMvFreeMakerPreviewUI.f142079f;
        String string = lh4Var2.getString(2);
        if (string == null || string.length() == 0) {
            xa3.u.A.c(lh4Var2, c0Var);
        } else {
            c0Var.invoke(Boolean.TRUE);
        }
        return f0.f319900a;
    }
}
