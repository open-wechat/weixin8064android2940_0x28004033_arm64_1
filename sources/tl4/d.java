package tl4;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Spanned;
import com.tencent.mapsdk.internal.rv;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FavoriteNoteClickReportStruct;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import rg0.j1;
import vz1.p4;
import wq4.al0;
import wq4.bl0;
import wq4.il0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public class d {

    /* renamed from: g */
    public long f365603g;

    /* renamed from: h */
    public long f365604h;

    /* renamed from: a */
    public List f365597a = null;

    /* renamed from: b */
    public sl4.a f365598b = null;

    /* renamed from: c */
    public zk0 f365599c = null;

    /* renamed from: d */
    public int f365600d = 0;

    /* renamed from: e */
    public int f365601e = 0;

    /* renamed from: f */
    public int f365602f = 0;

    /* renamed from: i */
    public boolean f365605i = false;

    /* renamed from: j */
    public boolean f365606j = false;

    public void A(int i16, boolean z16) {
        synchronized (this) {
            List list = this.f365597a;
            if (list != null && i16 >= 0 && i16 < list.size()) {
                for (int i17 = 0; i17 < this.f365597a.size(); i17++) {
                    if (i17 == i16) {
                        ((pl4.c) this.f365597a.get(i17)).f328356b = true;
                        ((pl4.c) this.f365597a.get(i17)).f328362h = z16;
                    } else {
                        ((pl4.c) this.f365597a.get(i17)).f328356b = false;
                        ((pl4.c) this.f365597a.get(i17)).f328362h = false;
                    }
                }
            }
        }
    }

    public void B(int i16, boolean z16, boolean z17) {
        s4.b(new f(this, i16, z16, z17));
    }

    public final String C(String str, int i16) {
        return String.format("<div><object data-type=\"%d\" id=\"%s\" name=\"%s\" class=\"item item-\"></object></div>", Integer.valueOf(i16), str, str);
    }

    public int D() {
        List list = this.f365597a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void E(pl4.c cVar, boolean z16) {
        if (cVar == null) {
            return;
        }
        if (cVar.c() != 1) {
            if (z16) {
                this.f365602f++;
                return;
            } else {
                this.f365602f--;
                return;
            }
        }
        int iD = xl4.c.d(((pl4.i) cVar).f328407s);
        if (z16) {
            this.f365601e += iD;
        } else {
            this.f365601e -= iD;
        }
    }

    public void a(final int i16, final pl4.c cVar, final boolean z16) {
        s4.b(new Runnable() { // from class: tl4.d$$b
            @Override // java.lang.Runnable
            public final void run() {
                boolean z17;
                sl4.a aVar;
                List list;
                d dVar = this.f365611d;
                pl4.c cVar2 = cVar;
                int i17 = i16;
                boolean z18 = z16;
                synchronized (dVar) {
                    if (dVar.f365597a != null) {
                        m2.j("MicroMsg.Note.NoteDataManager", "[add] item = " + cVar2 + ", mDataList = " + dVar.f365597a + ", position = " + i17 + ", mDataList size = " + dVar.f365597a.size(), null);
                    } else {
                        m2.j("MicroMsg.Note.NoteDataManager", "[add] item = " + cVar2 + ", mDataList = " + dVar.f365597a + ", position = " + i17, null);
                    }
                    if (cVar2 == null || (list = dVar.f365597a) == null || i17 < 0 || i17 > list.size()) {
                        z17 = false;
                    } else {
                        dVar.f365597a.add(i17, cVar2);
                        dVar.E(cVar2, true);
                        z17 = true;
                    }
                }
                if (z17 && z18 && (aVar = dVar.f365598b) != null) {
                    s4.b(new com.tencent.mm.plugin.wenote.ui.nativenote.o((NoteEditorUI) aVar, i17));
                    if (i17 <= 0) {
                        ((NoteEditorUI) dVar.f365598b).i7(i17, dVar.f365597a.size() - i17);
                    } else {
                        int i18 = i17 - 1;
                        ((NoteEditorUI) dVar.f365598b).i7(i18, dVar.f365597a.size() - i18);
                    }
                }
            }
        });
    }

    public void b(final pl4.c cVar, final boolean z16) {
        s4.b(new Runnable() { // from class: tl4.d$$d
            @Override // java.lang.Runnable
            public final void run() {
                boolean z17;
                sl4.a aVar;
                d dVar = this.f365616d;
                pl4.c cVar2 = cVar;
                boolean z18 = z16;
                synchronized (dVar) {
                    m2.j("MicroMsg.Note.NoteDataManager", "[add] item = " + cVar2 + ", type = " + cVar2.c() + ", mDataList = " + dVar.f365597a, null);
                    List list = dVar.f365597a;
                    if (list != null) {
                        list.add(cVar2);
                        dVar.E(cVar2, true);
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                }
                if (z17 && z18 && (aVar = dVar.f365598b) != null) {
                    s4.b(new com.tencent.mm.plugin.wenote.ui.nativenote.o((NoteEditorUI) aVar, dVar.f365597a.size() - 1));
                }
            }
        });
    }

    public final boolean c(int i16, pl4.c cVar, boolean z16) {
        boolean z17;
        sl4.a aVar;
        List list;
        if (this.f365597a != null) {
            m2.j("MicroMsg.Note.NoteDataManager", "[addWithOutSync] item = " + cVar + ", mDataList = " + this.f365597a + ", position = " + i16 + ", mDataList size = " + this.f365597a.size(), null);
        } else {
            m2.j("MicroMsg.Note.NoteDataManager", "[addWithOutSync] item = " + cVar + ", mDataList = " + this.f365597a + ", position = " + i16, null);
        }
        if (cVar == null || (list = this.f365597a) == null || i16 < 0 || i16 > list.size()) {
            z17 = false;
        } else {
            this.f365597a.add(i16, cVar);
            E(cVar, true);
            z17 = true;
        }
        if (z17 && z16 && (aVar = this.f365598b) != null) {
            s4.b(new com.tencent.mm.plugin.wenote.ui.nativenote.o((NoteEditorUI) aVar, i16));
            if (i16 > 0) {
                int i17 = i16 - 1;
                ((NoteEditorUI) this.f365598b).i7(i17, this.f365597a.size() - i17);
            } else {
                ((NoteEditorUI) this.f365598b).i7(i16, this.f365597a.size() - i16);
            }
        }
        return z17;
    }

    public final boolean d(pl4.c cVar, boolean z16) {
        boolean z17;
        sl4.a aVar;
        List list;
        m2.j("MicroMsg.Note.NoteDataManager", "[addWithOutSync] item = " + cVar + ", mDataList = " + this.f365597a, null);
        if (cVar == null || (list = this.f365597a) == null) {
            z17 = false;
        } else {
            list.add(cVar);
            E(cVar, true);
            z17 = true;
        }
        if (z17 && z16 && (aVar = this.f365598b) != null) {
            s4.b(new com.tencent.mm.plugin.wenote.ui.nativenote.o((NoteEditorUI) aVar, this.f365597a.size() - 1));
        }
        return z17;
    }

    public void e(int i16, int i17, boolean z16) {
        sl4.a aVar;
        sl4.a aVar2;
        m2.j("MicroMsg.Note.NoteDataManager", "checkMergeTextDataItem startPos: %d endPos: %d needNotify: %b", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16));
        synchronized (this) {
            try {
                List list = this.f365597a;
                if (list == null) {
                    return;
                }
                if (i16 <= 0) {
                    i16 = 0;
                }
                if (i17 >= list.size()) {
                    i17 = this.f365597a.size() - 1;
                }
                int i18 = -1;
                while (i17 > i16) {
                    pl4.c cVar = (pl4.c) this.f365597a.get(i17);
                    int i19 = i17 - 1;
                    pl4.c cVar2 = (pl4.c) this.f365597a.get(i19);
                    if (cVar != null && cVar.c() == 1 && cVar2 != null && cVar2.c() == 1) {
                        pl4.i iVar = (pl4.i) cVar;
                        pl4.i iVar2 = (pl4.i) cVar2;
                        if (!x8.K0(iVar.f328407s)) {
                            Spanned spannedA = rl4.a.a(iVar.f328407s);
                            Spanned spannedA2 = rl4.a.a(iVar2.f328407s);
                            iVar2.f328407s += "<br/>" + iVar.f328407s;
                            if (iVar.f328356b) {
                                iVar2.f328356b = true;
                                iVar2.f328362h = false;
                                int i26 = iVar.f328357c;
                                if (i26 == -1 || i26 >= spannedA.length()) {
                                    iVar2.f328357c = -1;
                                } else {
                                    iVar2.f328357c = spannedA2.length() + 1 + iVar.f328357c;
                                }
                            } else if (iVar2.f328356b && iVar2.f328357c == -1) {
                                iVar2.f328357c = spannedA2.length();
                            }
                        } else if (iVar.f328356b) {
                            iVar2.f328356b = true;
                            iVar2.f328362h = false;
                            iVar2.f328357c = -1;
                        }
                        m2.j("MicroMsg.Note.NoteDataManager", "checkMergeTextDataItem remove position: %d", Integer.valueOf(i17));
                        s4.b(new d$$f(this, i17, false));
                        if (z16 && (aVar2 = this.f365598b) != null) {
                            ((NoteEditorUI) aVar2).y1(i17);
                        }
                        i18 = i19;
                    }
                    i17 = i19;
                }
                if (i18 != -1 && z16 && (aVar = this.f365598b) != null) {
                    ((NoteEditorUI) aVar).i7(i18, this.f365597a.size() - i18);
                }
                y();
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    public boolean f(int i16, int i17) {
        boolean z16 = i16 >= 0;
        boolean z17 = i17 >= 0;
        if (!z16 || this.f365601e + i16 <= 16384) {
            return z17 && this.f365602f + i17 > 30;
        }
        return true;
    }

    public boolean g(ArrayList arrayList) {
        StringBuilder sb6 = new StringBuilder();
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            pl4.c cVar = (pl4.c) it.next();
            if (cVar.c() != 1) {
                i16++;
            } else {
                sb6.append(((pl4.i) cVar).f328407s);
            }
        }
        return f(xl4.c.d(sb6.toString()), i16);
    }

    public void h() {
        synchronized (this) {
            List<pl4.c> list = this.f365597a;
            if (list != null) {
                for (pl4.c cVar : list) {
                    cVar.f328356b = false;
                    cVar.f328362h = false;
                }
            }
        }
    }

    public void i() {
        List<pl4.c> list = this.f365597a;
        if (list != null) {
            for (pl4.c cVar : list) {
                cVar.f328356b = false;
                cVar.f328362h = false;
            }
        }
    }

    public String j() {
        String string;
        List list;
        synchronized (this) {
            if (this.f365600d == 0 && (list = this.f365597a) != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String strE = ((pl4.o) ((pl4.c) it.next())).e();
                    if (strE.startsWith("WeNote_")) {
                        int iO = x8.O(strE.substring(7), -1);
                        int i16 = this.f365600d;
                        if (iO <= i16) {
                            iO = i16;
                        }
                        this.f365600d = iO;
                    }
                }
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append("WeNote_");
            int i17 = this.f365600d + 1;
            this.f365600d = i17;
            sb6.append(i17);
            string = sb6.toString();
        }
        return string;
    }

    public final String k() {
        List list;
        if (this.f365600d == 0 && (list = this.f365597a) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strE = ((pl4.o) ((pl4.c) it.next())).e();
                if (strE.startsWith("WeNote_")) {
                    int iO = x8.O(strE.substring(7), -1);
                    int i16 = this.f365600d;
                    if (iO <= i16) {
                        iO = i16;
                    }
                    this.f365600d = iO;
                }
            }
        }
        StringBuilder sb6 = new StringBuilder("WeNote_");
        int i17 = this.f365600d + 1;
        this.f365600d = i17;
        sb6.append(i17);
        return sb6.toString();
    }

    public pl4.c l(int i16) {
        List list = this.f365597a;
        if (list == null || i16 < 0 || i16 >= list.size()) {
            return null;
        }
        return (pl4.c) this.f365597a.get(i16);
    }

    public ArrayList m() {
        m2.j("MicroMsg.Note.NoteDataManager", "[getBasicClone] mDataList = " + this.f365597a, null);
        if (this.f365597a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.f365597a.iterator();
            while (it.hasNext()) {
                arrayList.add(xl4.c.a((pl4.c) it.next(), null));
            }
        }
        m2.j("MicroMsg.Note.NoteDataManager", "[getBasicClone] destDataList = " + arrayList, null);
        return arrayList;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:366:0x033e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    public tl0 n(String str) throws Throwable {
        int i16;
        int i17;
        boolean z16;
        byte[] bytes;
        byte b16;
        x1 x1VarM;
        x1 x1VarM2;
        String str2;
        int i18;
        pl4.o oVar;
        int i19;
        pl4.o oVar2;
        String strT;
        if (x8.K0(str)) {
            m2.e("MicroMsg.Note.NoteDataManager", "getFavProtoItem error ,htmlstr is null or nil", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            List listC = j.f365657a.c(this.f365597a);
            int i26 = 0;
            while (true) {
                LinkedList linkedList = (LinkedList) listC;
                i16 = 4;
                i17 = 6;
                z16 = true;
                if (i26 >= linkedList.size()) {
                    break;
                }
                pl4.c cVar = (pl4.c) linkedList.get(i26);
                if (x8.K0(cVar.f328355a)) {
                    cVar.f328355a = ol4.k.b(cVar.toString(), 18);
                }
                if (cVar.c() == -1) {
                    if (arrayList.size() <= 0 || ((pl4.o) arrayList.get(arrayList.size() - 1)).f328384p != 1) {
                        pl4.i iVar = new pl4.i();
                        iVar.f328407s = "\n";
                        iVar.f328355a = cVar.f328355a;
                        iVar.f328383o = "-1";
                        iVar.f328384p = 1;
                        iVar.f328382n = null;
                        arrayList.add(iVar);
                    } else {
                        StringBuilder sb6 = new StringBuilder();
                        pl4.i iVar2 = (pl4.i) arrayList.get(arrayList.size() - 1);
                        sb6.append(iVar2.f328407s);
                        sb6.append("\n");
                        iVar2.f328407s = sb6.toString();
                    }
                } else if (cVar.c() >= -1) {
                    if ((cVar.c() == 6 || cVar.c() == 4) && x8.K0(((pl4.o) cVar).f328386r)) {
                        zk0 zk0Var = new zk0();
                        zk0Var.h0(cVar.f328355a);
                        zk0Var.l0(cVar.a());
                        String strC = ol4.k.c(zk0Var);
                        if (w6.k(strC)) {
                            m2.e("MicroMsg.Note.NoteDataManager", "getFavProtoItem,type = %d, localfile exsit,but localpath is null or nil, set path here", Integer.valueOf(cVar.c()));
                            ((pl4.o) cVar).f328386r = strC;
                        }
                    }
                    if (cVar.c() != 1) {
                        arrayList.add((pl4.o) cVar);
                    } else {
                        pl4.i iVar3 = (pl4.i) cVar;
                        if (!x8.K0(iVar3.f328407s)) {
                            if (arrayList.size() <= 0 || ((pl4.o) arrayList.get(arrayList.size() - 1)).c() != 1) {
                                pl4.i iVar4 = new pl4.i();
                                iVar4.f328407s = iVar3.f328407s;
                                iVar4.f328355a = iVar3.f328355a;
                                iVar4.f328383o = iVar3.f328383o;
                                iVar4.f328384p = iVar3.f328384p;
                                iVar4.f328382n = null;
                                arrayList.add(iVar4);
                            } else {
                                StringBuilder sb7 = new StringBuilder();
                                pl4.i iVar5 = (pl4.i) arrayList.get(arrayList.size() - 1);
                                sb7.append(iVar5.f328407s);
                                sb7.append(iVar3.f328407s);
                                iVar5.f328407s = sb7.toString();
                            }
                            int i27 = i26 + 1;
                            if (i27 < linkedList.size() && ((pl4.c) linkedList.get(i27)).c() == 1 && !x8.K0(((pl4.i) linkedList.get(i27)).f328407s)) {
                                StringBuilder sb8 = new StringBuilder();
                                pl4.i iVar6 = (pl4.i) arrayList.get(arrayList.size() - 1);
                                sb8.append(iVar6.f328407s);
                                sb8.append("<br/>");
                                iVar6.f328407s = sb8.toString();
                            }
                        } else if (arrayList.size() <= 0 || ((pl4.o) arrayList.get(arrayList.size() - 1)).c() != 1) {
                            pl4.i iVar7 = new pl4.i();
                            iVar7.f328407s = "<br/>";
                            iVar7.f328355a = iVar3.f328355a;
                            iVar7.f328383o = iVar3.f328383o;
                            iVar7.f328384p = iVar3.f328384p;
                            iVar7.f328382n = null;
                            arrayList.add(iVar7);
                        } else {
                            StringBuilder sb9 = new StringBuilder();
                            pl4.i iVar8 = (pl4.i) arrayList.get(arrayList.size() - 1);
                            sb9.append(iVar8.f328407s);
                            sb9.append("<br/>");
                            iVar8.f328407s = sb9.toString();
                        }
                    }
                }
                i26++;
            }
        }
        int i28 = 2;
        String strReplaceAll = Pattern.compile("</wx-", 2).matcher(Pattern.compile("<wx-", 2).matcher(str).replaceAll("<")).replaceAll("</");
        try {
            bytes = strReplaceAll.getBytes(rv.f32703b);
            b16 = false;
        } catch (UnsupportedEncodingException e16) {
            m2.n("MicroMsg.Note.NoteDataManager", e16, "", new Object[0]);
            m2.e("MicroMsg.Note.NoteDataManager", "writehtmlfile, use utf-8 encoding error,use default encoding,", null);
            bytes = null;
            b16 = true;
        }
        this.f365599c.k0(8);
        this.f365599c.w0("WeNoteHtmlFile");
        this.f365599c.B0(true);
        this.f365599c.l0(".htm");
        zk0 zk0Var2 = this.f365599c;
        zk0Var2.h0(ol4.k.b(zk0Var2.toString(), 18));
        String strC2 = ol4.k.c(this.f365599c);
        m2.j("MicroMsg.Note.NoteDataManager", "getFavProtoItem: save note html file, path is %s", strC2);
        r6 r6Var = new r6(strC2);
        if (r6Var.m()) {
            r6Var.l();
        }
        if (!r6Var.m()) {
            try {
                r6Var.k();
            } catch (IOException e17) {
                m2.n("MicroMsg.Note.NoteDataManager", e17, "", new Object[0]);
                return null;
            }
        }
        if (b16 == true || w6.T(strC2, bytes, 0, bytes.length) != 0) {
            m2.j("MicroMsg.Note.NoteDataManager", "writefile error,return", null);
            Context context = a3.f181960a;
            co.a.makeText(context, context.getString(R.string.ccq), 1).show();
            return null;
        }
        this.f365599c.V = strC2;
        m2.j("MicroMsg.Note.NoteDataManager", "do WNNoteBase.ConvertNote2FavProtoItem", null);
        zk0 zk0Var3 = this.f365599c;
        HashMap map = ol4.h.f320555s;
        LinkedList linkedList2 = new LinkedList();
        tl0 tl0Var = new tl0();
        if (zk0Var3 != null) {
            linkedList2.add(zk0Var3);
        } else if (!x8.K0(strReplaceAll) && strReplaceAll.length() > 0) {
            String strB = p4.b();
            zk0 zk0Var4 = new zk0();
            zk0Var4.k0(8);
            zk0Var4.w0("WeNoteHtmlFile");
            zk0Var4.B0(true);
            zk0Var4.u0(w6.l(strB));
            zk0Var4.l0(".htm");
            linkedList2.add(zk0Var4);
            String strC3 = ol4.k.c(zk0Var4);
            if (!w6.k(strC3)) {
                w6.c(strB, strC3);
            }
            zk0Var4.V = strC3;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            pl4.o oVar3 = (pl4.o) it.next();
            if (oVar3 != null) {
                zk0 zk0Var5 = oVar3.f328382n;
                if (zk0Var5 == null) {
                    zk0 zk0Var6 = new zk0();
                    al0 al0Var = new al0();
                    bl0 bl0Var = new bl0();
                    bl0Var.m(i17);
                    al0Var.f394860d = bl0Var;
                    zk0Var6.A1 = al0Var;
                    switch (oVar3.f328384p) {
                        case 1:
                            if (ol4.h.f320556t) {
                                i18 = i28;
                                oVar = oVar3;
                                i19 = 6;
                            } else {
                                ol4.h hVar = ((ol4.f) ol4.f.aa()).f320551d;
                                if (hVar == null) {
                                    i18 = i28;
                                    oVar = oVar3;
                                    i19 = 6;
                                } else {
                                    String strH = hVar.h();
                                    ol4.i iVar9 = hVar.f320562i;
                                    String strA = iVar9.a(strH);
                                    boolean zG = hVar.g();
                                    FavoriteNoteClickReportStruct favoriteNoteClickReportStruct = new FavoriteNoteClickReportStruct();
                                    oVar = oVar3;
                                    i19 = 6;
                                    favoriteNoteClickReportStruct.f53505d = 6;
                                    favoriteNoteClickReportStruct.f53507f = favoriteNoteClickReportStruct.b("noteid", strA, true);
                                    favoriteNoteClickReportStruct.f53508g = zG ? 1 : 0;
                                    favoriteNoteClickReportStruct.f53506e = favoriteNoteClickReportStruct.b("sessionID", iVar9.f320569a, true);
                                    favoriteNoteClickReportStruct.k();
                                    if (m2.g() <= 1) {
                                        i18 = 2;
                                        String strN = favoriteNoteClickReportStruct.n();
                                        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
                                        m2.j("MicroMsg.WNNoteReporter", "report%s %s", 14547, wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
                                    } else {
                                        i18 = 2;
                                    }
                                }
                                ol4.h.f320556t = true;
                            }
                            zk0Var6.k0(1);
                            zk0Var6.A0(true);
                            zk0Var6.B0(true);
                            oVar2 = oVar;
                            zk0Var6.h0(oVar2.f328355a);
                            zk0Var6.p0(xl4.b.a(((pl4.i) oVar).f328407s));
                            if (!x8.K0(zk0Var6.f416081f) && zk0Var6.f416081f.length() > 1000) {
                                zk0Var6.p0(zk0Var6.f416081f.substring(0, 1000));
                            }
                            zk0Var6.w0(oVar2.f328383o);
                            linkedList2.add(zk0Var6);
                            i28 = i18;
                            i17 = i19;
                            i16 = 4;
                            break;
                        case 2:
                            zk0Var6.k0(i28);
                            pl4.q qVar = (pl4.q) oVar3;
                            String origPath = qVar.f328389s;
                            zk0Var6.V = origPath;
                            if (x8.K0(qVar.f328355a)) {
                                zk0Var6.h0(ol4.k.b(qVar.toString(), 18));
                                Bitmap.CompressFormat format = Bitmap.CompressFormat.JPEG;
                                String thumbFullPath = ol4.k.e(zk0Var6);
                                kotlin.jvm.internal.o.g(origPath, "origPath");
                                kotlin.jvm.internal.o.g(format, "format");
                                kotlin.jvm.internal.o.g(thumbFullPath, "thumbFullPath");
                                if (com.tencent.mm.sdk.platformtools.x.u(origPath, 150, 150, format, 90, thumbFullPath, true) && (strT = com.tencent.mm.sdk.platformtools.x.T(origPath)) != null) {
                                    com.tencent.mm.sdk.platformtools.x.H0(strT, thumbFullPath);
                                }
                                zk0Var6.W = ol4.k.e(zk0Var6);
                            } else {
                                zk0Var6.h0(oVar3.f328355a);
                                zk0Var6.W = qVar.f328386r;
                            }
                            zk0Var6.k0(i28);
                            i18 = i28;
                            oVar2 = oVar3;
                            i19 = 6;
                            zk0Var6.w0(oVar2.f328383o);
                            linkedList2.add(zk0Var6);
                            i28 = i18;
                            i17 = i19;
                            i16 = 4;
                            break;
                        case 3:
                            zk0Var6.k0(i17);
                            pl4.s sVar = (pl4.s) oVar3;
                            zk0Var6.h0(oVar3.f328355a);
                            il0 il0Var = new il0();
                            il0Var.w(sVar.f328403w);
                            il0Var.x(sVar.f328400t);
                            il0Var.y(sVar.f328401u);
                            il0Var.G((int) sVar.f328402v);
                            il0Var.E(sVar.f328399s);
                            il0Var.D(sVar.f328404x);
                            il0Var.u(sVar.f328405y);
                            il0Var.A(sVar.f328406z);
                            il0Var.z(sVar.A);
                            il0Var.B(sVar.B);
                            il0Var.C(sVar.C);
                            il0Var.s(sVar.D);
                            il0Var.t(sVar.E);
                            zk0Var6.A0(true);
                            zk0Var6.B0(true);
                            zk0Var6.A1.f394861e = il0Var;
                            i18 = i28;
                            oVar2 = oVar3;
                            i19 = 6;
                            zk0Var6.w0(oVar2.f328383o);
                            linkedList2.add(zk0Var6);
                            i28 = i18;
                            i17 = i19;
                            i16 = 4;
                            break;
                        case 4:
                            zk0Var6.k0(3);
                            pl4.v vVar = (pl4.v) oVar3;
                            zk0Var6.h0(oVar3.f328355a);
                            String str3 = vVar.f328386r;
                            if (!x8.K0(str3) && str3.length() != 0) {
                                zk0Var6.V = str3;
                                zk0Var6.r0(vVar.f328415w);
                                zk0Var6.B0(true);
                                zk0Var6.l0(vVar.f328411s);
                                i18 = i28;
                                oVar2 = oVar3;
                                i19 = i17;
                                zk0Var6.w0(oVar2.f328383o);
                                linkedList2.add(zk0Var6);
                                i28 = i18;
                                i17 = i19;
                                i16 = 4;
                                break;
                            } else {
                                break;
                            }
                            break;
                        case 5:
                            zk0Var6.k0(8);
                            pl4.u uVar = (pl4.u) oVar3;
                            zk0Var6.h0(oVar3.f328355a);
                            zk0Var6.V = uVar.f328386r;
                            zk0Var6.B0(true);
                            zk0Var6.R0(uVar.f328408s);
                            zk0Var6.p0(uVar.f328409t);
                            zk0Var6.l0(uVar.f328410u);
                            i18 = i28;
                            oVar2 = oVar3;
                            i19 = i17;
                            zk0Var6.w0(oVar2.f328383o);
                            linkedList2.add(zk0Var6);
                            i28 = i18;
                            i17 = i19;
                            i16 = 4;
                            break;
                        case 6:
                            zk0Var6.k0(i16);
                            pl4.k kVar = (pl4.k) oVar3;
                            zk0Var6.h0(oVar3.f328355a);
                            zk0Var6.V = kVar.f328386r;
                            zk0Var6.W = kVar.f328369s;
                            com.tencent.mm.feature.sight.api.o oVar4 = (com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class);
                            String str4 = kVar.f328386r;
                            ((n90.e) oVar4).getClass();
                            com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str4, true);
                            if (bVarC != null) {
                                zk0Var6.r0(bVarC.a());
                            } else {
                                zk0Var6.r0(1);
                            }
                            zk0Var6.l0(kVar.f328371u);
                            i18 = i28;
                            oVar2 = oVar3;
                            i19 = i17;
                            zk0Var6.w0(oVar2.f328383o);
                            linkedList2.add(zk0Var6);
                            i28 = i18;
                            i17 = i19;
                            i16 = 4;
                            break;
                        default:
                            i18 = i28;
                            oVar2 = oVar3;
                            i19 = i17;
                            zk0Var6.w0(oVar2.f328383o);
                            linkedList2.add(zk0Var6);
                            i28 = i18;
                            i17 = i19;
                            i16 = 4;
                            break;
                    }
                } else {
                    if (zk0Var5.I == 20) {
                        zk0Var5.k0(3);
                    }
                    oVar3.f328382n.w0(oVar3.f328383o);
                    linkedList2.add(oVar3.f328382n);
                }
            }
        }
        m2.j("MicroMsg.WNNoteBase", "do WNNoteBase.setExtraInfo", null);
        if (linkedList2.size() > 0) {
            int size = linkedList2.size();
            int i29 = 0;
            while (i29 < size) {
                zk0 zk0Var7 = (zk0) linkedList2.get(i29);
                if (i29 > 0 && x8.K0(zk0Var7.f416107s)) {
                    zk0Var7.h0(ol4.k.b(zk0Var7.toString(), 18));
                    int i36 = i29 - 1;
                    pl4.o oVar5 = (i36 < 0 || i36 >= arrayList.size() || arrayList.size() <= 0) ? null : (pl4.o) arrayList.get(i36);
                    if (oVar5 != null && (str2 = oVar5.f328383o) != null && str2.equals(zk0Var7.G1)) {
                        oVar5.f328355a = zk0Var7.T;
                    }
                }
                if (i29 <= 0 || x8.K0(zk0Var7.f416107s) || x8.K0(zk0Var7.f416111u)) {
                    m2.j("MicroMsg.WNNoteBase", "datalist.get[%d].type = %d", Integer.valueOf(i29), Integer.valueOf(zk0Var7.I));
                    String str5 = zk0Var7.V;
                    if (w6.k(str5)) {
                        m2.j("MicroMsg.WNNoteBase", "datapath exist,pathname:%s", str5);
                        String strQ = w6.q(str5);
                        String strG = rj.k.g(w6.O(str5, 0, 256));
                        zk0Var7.t0(strQ);
                        zk0Var7.v0(strG);
                        z7 z7VarA = z7.a(str5);
                        String str6 = z7VarA.f199965f;
                        if (str6 != null) {
                            String strK = e8.k(str6, false, false);
                            if (!str6.equals(strK)) {
                                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                            }
                        }
                        z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                        zk0Var7.u0((z2VarO.a() && (x1VarM2 = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM2.f199919c : 0L);
                        String strC4 = ol4.k.c(zk0Var7);
                        boolean zK = w6.k(strC4);
                        if (!str5.equals(strC4) && !zK && !"WeNoteHtmlFile".equals(zk0Var7.G1)) {
                            w6.c(str5, strC4);
                        }
                    } else {
                        m2.e("MicroMsg.WNNoteBase", "datapath not exist, %s not exist!", str5);
                    }
                    String str7 = zk0Var7.W;
                    if (w6.k(str7)) {
                        m2.j("MicroMsg.WNNoteBase", "thumbPath exist,pathname:%s", str7);
                        String strQ2 = w6.q(str7);
                        String strF = rj.k.f(str7, 0, 256);
                        zk0Var7.Q0(strQ2);
                        zk0Var7.P0(strF);
                        z7 z7VarA2 = z7.a(str7);
                        String str8 = z7VarA2.f199965f;
                        if (str8 != null) {
                            String strK2 = e8.k(str8, false, false);
                            if (!str8.equals(strK2)) {
                                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                            }
                        }
                        z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
                        zk0Var7.O0((z2VarO2.a() && (x1VarM = z2VarO2.f199952a.m(z2VarO2.f199953b)) != null) ? x1VarM.f199919c : 0L);
                        String strE = ol4.k.e(zk0Var7);
                        if (!str7.equals(strE) && !w6.k(strE)) {
                            w6.c(str7, strE);
                        }
                    } else {
                        m2.e("MicroMsg.WNNoteBase", "thumbPath not exist, pathname:%s", str7);
                    }
                } else {
                    zk0Var7.A0(z16);
                    zk0Var7.B0(z16);
                }
                i29++;
                z16 = true;
            }
        }
        tl0Var.d(linkedList2);
        return tl0Var;
    }

    public int o() {
        synchronized (this) {
            if (this.f365597a == null) {
                return -1;
            }
            for (int i16 = 0; i16 < this.f365597a.size(); i16++) {
                pl4.c cVar = (pl4.c) this.f365597a.get(i16);
                if (cVar != null && cVar.c() != -3 && cVar.c() != -2) {
                    return i16;
                }
            }
            return -1;
        }
    }

    public String p(boolean z16) {
        String str = "";
        synchronized (this) {
            List list = this.f365597a;
            if (list != null && list.size() > 0) {
                for (int i16 = 0; i16 < this.f365597a.size(); i16++) {
                    pl4.c cVar = (pl4.c) this.f365597a.get(i16);
                    int iC = cVar.c();
                    if (iC == -1) {
                        str = str + "<hr/>";
                    } else if (iC != 20) {
                        switch (iC) {
                            case 1:
                                pl4.i iVar = (pl4.i) cVar;
                                if (x8.K0(iVar.f328407s)) {
                                    str = str + "<br/>";
                                    if (z16) {
                                        m2.j("MicroMsg.Note.NoteDataManager", "[getHtmlContent] textDataItem content null or nil", null);
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    str = (iVar.f328407s.startsWith("<wx-p") || iVar.f328407s.startsWith("<p")) ? str + iVar.f328407s : str + "<p>" + iVar.f328407s + "</p>";
                                    int i17 = i16 + 1;
                                    if (i17 >= this.f365597a.size() || ((pl4.c) this.f365597a.get(i17)).c() != 1 || x8.K0(((pl4.i) this.f365597a.get(i17)).f328407s)) {
                                        break;
                                    } else {
                                        str = str + "<br/>";
                                        break;
                                    }
                                }
                            case 2:
                                str = str + C(((pl4.f) cVar).f328383o, 2);
                                break;
                            case 3:
                                str = str + C(((pl4.g) cVar).f328383o, 3);
                                break;
                            case 4:
                                pl4.l lVar = (pl4.l) cVar;
                                str = str + C(lVar.f328383o, lVar.c());
                                break;
                            case 5:
                                str = str + C(((pl4.d) cVar).f328383o, 5);
                                break;
                            case 6:
                                str = str + C(((pl4.k) cVar).f328383o, 6);
                                break;
                            case 7:
                                str = str + ((pl4.p) cVar).g();
                                break;
                        }
                    } else {
                        str = str + C(((pl4.b) cVar).f328383o, 20);
                    }
                }
                String strReplaceAll = str.replaceAll("\n", "<br/>");
                if (this.f365606j) {
                    strReplaceAll = String.format("<head image-show-type = \"%s\"></head>", 1) + strReplaceAll;
                }
                m2.j("MicroMsg.Note.NoteDataManager", "[getHtmlContent] exportHtmlStr = " + strReplaceAll, null);
                return strReplaceAll;
            }
            if (z16) {
                List list2 = this.f365597a;
                if (list2 == null) {
                    m2.e("MicroMsg.Note.NoteDataManager", "[getHtmlContent] dataList == null return empty html", null);
                } else if (list2.size() <= 0) {
                    m2.e("MicroMsg.Note.NoteDataManager", "[getHtmlContent] mDataList.size() <= 0 return empty html", null);
                } else {
                    m2.e("MicroMsg.Note.NoteDataManager", "[getHtmlContent] incomprehensible case return empty html", null);
                }
            }
            return "";
        }
    }

    public int q() {
        synchronized (this) {
            List list = this.f365597a;
            if (list == null) {
                return -1;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                pl4.c cVar = (pl4.c) this.f365597a.get(size);
                if (cVar != null && cVar.c() != -3 && cVar.c() != -2) {
                    return size;
                }
            }
            return -1;
        }
    }

    public String r(String str) {
        synchronized (this) {
            if (this.f365597a != null) {
                for (int i16 = 0; i16 < this.f365597a.size(); i16++) {
                    boolean z16 = true;
                    if (((pl4.c) this.f365597a.get(i16)).c() == 1) {
                        String strReplace = xl4.b.a(((pl4.i) this.f365597a.get(i16)).f328407s).replace("&lt;", "<").replace("&gt;", ">").replace("\u00a0", " ");
                        if (!x8.K0(strReplace)) {
                            String[] strArrSplit = strReplace.split("\n");
                            int i17 = 0;
                            while (true) {
                                if (i17 >= strArrSplit.length) {
                                    z16 = false;
                                    break;
                                }
                                if (!x8.K0(strArrSplit[i17].trim())) {
                                    str = strArrSplit[i17];
                                    break;
                                }
                                i17++;
                            }
                            if (z16) {
                                break;
                            }
                        }
                    }
                }
            }
        }
        return str.length() > 1000 ? str.substring(0, 1000) : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean s(java.util.List r17, int r18, int r19, com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText r20) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tl4.d.s(java.util.List, int, int, com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText):boolean");
    }

    public int t(pl4.c cVar, WXRTEditText wXRTEditText, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26) {
        if (cVar == null) {
            return -1;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar);
        return u(arrayList, wXRTEditText, z16, z17, z18, z19, z26);
    }

    /* JADX WARN: Removed duplicated region for block: B:277:0x01cd A[Catch: all -> 0x01df, TryCatch #0 {all -> 0x01df, blocks: (B:237:0x00c5, B:238:0x00d1, B:240:0x00d7, B:242:0x00e6, B:292:0x020a, B:243:0x00e9, B:245:0x00f3, B:247:0x00f5, B:249:0x00fe, B:251:0x0104, B:253:0x0130, B:255:0x0138, B:256:0x0141, B:258:0x015e, B:260:0x016d, B:261:0x0175, B:274:0x01c2, B:275:0x01c7, B:277:0x01cd, B:279:0x01dc, B:262:0x0182, B:264:0x0188, B:266:0x0190, B:267:0x0198, B:268:0x01ae, B:270:0x01b8, B:272:0x01bc, B:282:0x01e2, B:284:0x01e8, B:285:0x01ea, B:286:0x01f0, B:288:0x01f6, B:290:0x0205), top: B:334:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x024f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int u(java.util.ArrayList r15, com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText r16, boolean r17, boolean r18, boolean r19, boolean r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tl4.d.u(java.util.ArrayList, com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText, boolean, boolean, boolean, boolean, boolean):int");
    }

    public void v() {
        this.f365598b = null;
        List list = this.f365597a;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((pl4.c) it.next()).d();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x013e A[Catch: all -> 0x0152, TryCatch #0 {all -> 0x0152, blocks: (B:160:0x005c, B:162:0x0061, B:164:0x0067, B:166:0x0072, B:168:0x0078, B:171:0x0080, B:173:0x00a1, B:175:0x00a9, B:176:0x00b2, B:178:0x00cf, B:180:0x00de, B:181:0x00e6, B:194:0x0133, B:195:0x0138, B:197:0x013e, B:199:0x014d, B:218:0x019d, B:182:0x00f3, B:184:0x00f9, B:186:0x0101, B:187:0x0109, B:188:0x011f, B:190:0x0129, B:192:0x012d, B:203:0x0155, B:207:0x0164, B:208:0x017a, B:206:0x0160, B:211:0x017e, B:212:0x0180, B:213:0x0185, B:215:0x018b, B:217:0x019a), top: B:251:0x005c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int w(java.util.ArrayList r8, int r9, int r10, int r11, int r12, boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tl4.d.w(java.util.ArrayList, int, int, int, int, boolean, boolean):int");
    }

    public void x(pl4.c cVar) {
        if (cVar == null) {
            return;
        }
        pl4.o oVar = (pl4.o) cVar;
        if (oVar.c() > 1) {
            if (oVar instanceof pl4.p) {
                oVar.f328383o = k();
                for (pl4.c cVar2 : ((pl4.p) oVar).f328387s) {
                    if (cVar2 instanceof pl4.o) {
                        ((pl4.o) cVar2).f328383o = k();
                    }
                }
            } else if (x8.K0(oVar.f328383o)) {
                oVar.f328383o = k();
            }
            ol4.h hVar = ((ol4.f) ol4.f.aa()).f320551d;
            if (hVar == null) {
                m2.e("MicroMsg.Note.NoteDataManager", "processItem,item is %s, but get wnnote base is null", cVar.toString());
            } else {
                Map map = hVar.f320561h;
                if (map == null) {
                    m2.e("MicroMsg.Note.NoteDataManager", "processItem,item is %s, but mEditorIdToDataItem is null", cVar.toString());
                } else {
                    map.put(oVar.f328383o, oVar);
                }
            }
        }
        if (x8.K0(cVar.f328355a)) {
            cVar.f328355a = ol4.k.b(cVar.toString(), 18);
        }
    }

    public void y() {
        j1.e().j(new g(this));
    }

    public void z(final int i16, final boolean z16, final ul4.e eVar) {
        s4.b(new Runnable() { // from class: tl4.d$$a
            @Override // java.lang.Runnable
            public final void run() {
                sl4.a aVar;
                d dVar = this.f365607d;
                int i17 = i16;
                boolean z17 = z16;
                ul4.e eVar2 = eVar;
                synchronized (dVar) {
                    if (dVar.f365597a != null) {
                        m2.j("MicroMsg.Note.NoteDataManager", "[remove] , mDataList = " + dVar.f365597a + ", position = " + i17 + ", mDataList size = " + dVar.f365597a.size(), null);
                    } else {
                        m2.j("MicroMsg.Note.NoteDataManager", "[remove] , mDataList = " + dVar.f365597a + ", position = " + i17, null);
                    }
                    List list = dVar.f365597a;
                    boolean z18 = false;
                    if (list != null && i17 >= 0 && i17 < list.size()) {
                        if (j.f365657a.d(i17, z17, dVar.f365597a, eVar2, dVar)) {
                            sl4.a aVar2 = dVar.f365598b;
                            if (aVar2 != null) {
                                ((NoteEditorUI) aVar2).h7();
                            }
                            return;
                        } else {
                            dVar.E((pl4.c) dVar.f365597a.get(i17), false);
                            dVar.f365597a.remove(i17);
                            z18 = true;
                        }
                    }
                    if (z18 && z17 && (aVar = dVar.f365598b) != null) {
                        ((NoteEditorUI) aVar).y1(i17);
                        if (i17 <= 0) {
                            ((NoteEditorUI) dVar.f365598b).i7(i17, dVar.f365597a.size() - i17);
                        } else {
                            int i18 = i17 - 1;
                            ((NoteEditorUI) dVar.f365598b).i7(i18, dVar.f365597a.size() - i18);
                        }
                    }
                }
            }
        });
    }
}
