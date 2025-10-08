package vh2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import d05.z;
import di5.l;
import dl2.s;
import dl2.t;
import j42.y;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.b0;
import ph5.n0;
import ug2.g0;
import wq4.dr2;
import wq4.o22;
import wq4.p22;
import wq4.zq2;

/* loaded from: classes9.dex */
public final class f extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ p22 f381770d;

    /* renamed from: e */
    public final /* synthetic */ zq2 f381771e;

    /* renamed from: f */
    public final /* synthetic */ h f381772f;

    /* renamed from: g */
    public final /* synthetic */ dr2 f381773g;

    /* renamed from: h */
    public final /* synthetic */ boolean f381774h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(p22 p22Var, zq2 zq2Var, h hVar, dr2 dr2Var, boolean z16) {
        super(1);
        this.f381770d = p22Var;
        this.f381771e = zq2Var;
        this.f381772f = hVar;
        this.f381773g = dr2Var;
        this.f381774h = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        yh2.b bVar;
        yh2.c it = (yh2.c) obj;
        o.g(it, "it");
        p22 p22Var = this.f381770d;
        int i16 = p22Var.f406997e;
        zq2 containerInfo = this.f381771e;
        if (i16 == 11) {
            o.f(containerInfo, "$containerInfo");
            bVar = new yh2.d(containerInfo, p22Var);
        } else if (i16 == 10) {
            o.f(containerInfo, "$containerInfo");
            bVar = new yh2.a(containerInfo, p22Var);
        } else {
            o.f(containerInfo, "$containerInfo");
            bVar = new yh2.b(containerInfo, p22Var);
        }
        LinkedList<o22> linkedList = p22Var.f407000h;
        ArrayList arrayList = bVar.f436940e;
        h hVar = this.f381772f;
        if (linkedList != null) {
            boolean z16 = this.f381774h;
            for (o22 o22Var : linkedList) {
                FinderObject finderObject = (FinderObject) o22Var.getCustom(2);
                if (finderObject != null) {
                    s sVar = t.f214868a;
                    List listC = b0.c(finderObject);
                    int iD = y.d(0);
                    Activity context = hVar.f381776a;
                    o.g(context, "context");
                    z zVar = z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    FinderItem finderItem = (FinderItem) n0.X(sVar.j(listC, iD, ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3()));
                    if (finderItem != null) {
                        int integer = o22Var.getInteger(1);
                        if (integer == 4) {
                            arrayList.add(new ug2.b0(finderItem, o22Var, p22Var, o22Var.getString(8), z16));
                        } else if (integer == 13) {
                            arrayList.add(new g0(finderItem, o22Var, p22Var, o22Var.getString(8), z16));
                        }
                    }
                }
            }
        }
        String themeId = hVar.f381782g;
        String str = containerInfo.f416335e;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        dr2 dr2Var = this.f381773g;
        o.g(themeId, "themeId");
        it.f436944g.D3(themeId, str2, 0, 0, arrayList, dr2Var != null ? dr2Var.f397529i : null, dr2Var);
        return f0.f319900a;
    }
}
