package pi3;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import vj.k6;

/* loaded from: classes3.dex */
public final class b2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f327536d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q2 f327537e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(ArrayList arrayList, q2 q2Var, Continuation continuation) {
        super(2, continuation);
        this.f327536d = arrayList;
        this.f327537e = q2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b2(this.f327536d, this.f327537e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b2 b2Var = (b2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        qe0.m mVarE;
        qe0.a1 a1VarG;
        qe0.c cVarC;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Iterator it = this.f327536d.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            oh5.f0 f0Var = oh5.f0.f319900a;
            if (!zHasNext) {
                return f0Var;
            }
            qe0.i iVar = (qe0.i) it.next();
            qe0.d1 d1Var = iVar.f335886a;
            StringBuilder sb6 = new StringBuilder("editDataEventFlow >> operateType: ");
            sb6.append(d1Var);
            sb6.append(", editType: ");
            qe0.k kVar = iVar.f335887b;
            sb6.append(kVar.f335896a);
            sb6.append(", editId: ");
            sb6.append(kVar.f335897b);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", sb6.toString(), null);
            int iOrdinal = kVar.f335896a.ordinal();
            q2 q2Var = this.f327537e;
            if (iOrdinal == 0) {
                String str = kVar.f335897b;
                q2Var.getClass();
                qe0.d1 d1Var2 = qe0.d1.f335859d;
                k6 k6Var = k6.DOODLE;
                if (d1Var == d1Var2) {
                    qe0.c cVarC2 = q2Var.E().f335957i.c(str);
                    if (cVarC2 != null) {
                        int iOrdinal2 = cVarC2.f335844c.ordinal();
                        if (iOrdinal2 == 1) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealBrush UNDO >> is brush", null);
                            qq4.q qVar = q2Var.f327655p;
                            if (qVar != null) {
                                new qq4.a((qq4.n) qVar).b(k6Var, -4, str);
                            }
                            yi3.h.c(yi3.h.f437076a, "KEY_CLICK_UNDO_PEN", 0, 2, null);
                        } else if (iOrdinal2 == 2) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealBrush UNDO >> is brush_eraser", null);
                            qq4.q qVar2 = q2Var.f327655p;
                            if (qVar2 != null) {
                                new qq4.a((qq4.n) qVar2).b(k6Var, -4, str);
                            }
                            yi3.h.c(yi3.h.f437076a, "KEY_CLICK_UNDO_PEN_ERASER", 0, 2, null);
                        }
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealBrush UNDO >> data is error ".concat(str), null);
                    }
                } else if (d1Var == qe0.d1.f335860e && (cVarC = q2Var.E().f335957i.c(str)) != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealBrush Forward", null);
                    qq4.q qVar3 = q2Var.f327655p;
                    if (qVar3 != null) {
                        new qq4.a((qq4.n) qVar3).b(k6Var, -2, str);
                    }
                    int iOrdinal3 = cVarC.f335844c.ordinal();
                    if (iOrdinal3 == 1) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealBrush forward >> DoodleType.BRUSH", null);
                        yi3.h.c(yi3.h.f437076a, "KEY_CLICK_REDO_PEN", 0, 2, null);
                    } else if (iOrdinal3 == 2) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealBrush forward >> DoodleType.BRUSH_ERASER", null);
                        yi3.h.c(yi3.h.f437076a, "KEY_CLICK_REDO_PEN_ERASER", 0, 2, null);
                    }
                }
            } else if (iOrdinal == 1) {
                String str2 = kVar.f335897b;
                q2Var.getClass();
                qe0.d1 d1Var3 = qe0.d1.f335859d;
                k6 k6Var2 = k6.MOSAIC;
                if (d1Var == d1Var3) {
                    qe0.w0 w0VarF = q2Var.E().f335957i.f(str2);
                    if (w0VarF != null) {
                        int iOrdinal4 = w0VarF.f335975c.ordinal();
                        if (iOrdinal4 == 1 || iOrdinal4 == 2) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealMosaic UNDO", null);
                            qq4.q qVar4 = q2Var.f327655p;
                            if (qVar4 != null) {
                                new qq4.a((qq4.n) qVar4).b(k6Var2, -4, str2);
                            }
                            yi3.h.c(yi3.h.f437076a, "KEY_CLICK_UNDO_MOSAIC", 0, 2, null);
                        } else if (iOrdinal4 == 3) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealMosaic UNDO >> is nrush_eraser so is same to forward undo", null);
                            qq4.q qVar5 = q2Var.f327655p;
                            if (qVar5 != null) {
                                new qq4.a((qq4.n) qVar5).b(k6Var2, -4, str2);
                            }
                            yi3.h.c(yi3.h.f437076a, "KEY_CLICK_UNDO_MOSAIC_ERASER", 0, 2, null);
                        }
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealBrush UNDO >> data is error ".concat(str2), null);
                    }
                } else if (d1Var == qe0.d1.f335860e) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealMosaic Forward", null);
                    qe0.w0 w0VarF2 = q2Var.E().f335957i.f(str2);
                    if (w0VarF2 != null) {
                        qq4.q qVar6 = q2Var.f327655p;
                        if (qVar6 != null) {
                            new qq4.a((qq4.n) qVar6).b(k6Var2, -2, str2);
                        }
                        int iOrdinal5 = w0VarF2.f335975c.ordinal();
                        if (iOrdinal5 == 1 || iOrdinal5 == 2) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "FORWARD MOSAIC " + w0VarF2.f335829a, null);
                            yi3.h.c(yi3.h.f437076a, "KEY_CLICK_REDO_MOSAIC", 0, 2, null);
                        } else if (iOrdinal5 == 3) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "FORWARD MOSAIC_ERASER", null);
                            yi3.h.c(yi3.h.f437076a, "KEY_CLICK_REDO_MOSAIC_ERASER", 0, 2, null);
                        }
                    }
                }
            } else if (iOrdinal != 2) {
                k6 k6Var3 = k6.TEXT;
                if (iOrdinal == 3) {
                    String str3 = kVar.f335897b;
                    q2Var.getClass();
                    int iOrdinal6 = d1Var.ordinal();
                    if (iOrdinal6 == 0) {
                        qe0.a1 a1VarG2 = q2Var.E().f335957i.g(str3);
                        if (a1VarG2 != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealText >> UNDO >> " + a1VarG2.f335832c + ", " + str3 + ", " + a1VarG2.f335838i, null);
                            yi3.h.c(yi3.h.f437076a, "KEY_CLICK_UNDO_TEXT", 0, 2, null);
                            int iOrdinal7 = a1VarG2.f335832c.ordinal();
                            if (iOrdinal7 == 0) {
                                qq4.q qVar7 = q2Var.f327655p;
                                if (qVar7 != null) {
                                    new qq4.a((qq4.n) qVar7).b(k6Var3, -1, str3);
                                }
                            } else if (iOrdinal7 == 1) {
                                qq4.q qVar8 = q2Var.f327655p;
                                if (qVar8 != null) {
                                    new qq4.a((qq4.n) qVar8).b(k6Var3, -3, str3);
                                }
                            } else {
                                if (iOrdinal7 != 2) {
                                    throw new oh5.j();
                                }
                                qq4.q qVar9 = q2Var.f327655p;
                                if (qVar9 != null) {
                                    new qq4.a((qq4.n) qVar9).b(k6Var3, -4, str3);
                                }
                            }
                        } else {
                            continue;
                        }
                    } else if (iOrdinal6 == 1) {
                        qe0.a1 a1VarG3 = q2Var.E().f335957i.g(str3);
                        if (a1VarG3 != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealText >> FORWARD >> " + a1VarG3.f335832c + ", " + str3 + ", " + a1VarG3.f335838i, null);
                            qq4.q qVar10 = q2Var.f327655p;
                            if (qVar10 != null) {
                                new qq4.a((qq4.n) qVar10).b(k6Var3, -2, str3);
                            }
                            yi3.h.c(yi3.h.f437076a, "KEY_CLICK_REDO_TEXT", 0, 2, null);
                        }
                    } else if (iOrdinal6 == 2 && (a1VarG = q2Var.E().f335957i.g(str3)) != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealText EDIT >> " + a1VarG.f335832c + ", " + str3, null);
                        qq4.q qVar11 = q2Var.f327655p;
                        if (qVar11 != null) {
                            new qq4.a((qq4.n) qVar11).a(k6Var3);
                        }
                        qq4.q qVar12 = q2Var.f327655p;
                        if (qVar12 != null) {
                            ((qq4.n) qVar12).v(q2Var.B);
                        }
                        qq4.q qVar13 = q2Var.f327655p;
                        if (qVar13 != null) {
                            ((qq4.n) qVar13).r(a1VarG.f335833d, a1VarG.f335834e, a1VarG.f335835f, a1VarG.f335836g);
                        }
                    }
                } else if (iOrdinal != 4) {
                    continue;
                } else {
                    String str4 = kVar.f335897b;
                    q2Var.getClass();
                    int iOrdinal8 = d1Var.ordinal();
                    k6 k6Var4 = k6.EMOJI;
                    if (iOrdinal8 == 0) {
                        qe0.m mVarE2 = q2Var.E().f335957i.e(str4);
                        if (mVarE2 != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealEmoji UNDO >> " + mVarE2.f335911c + " editId: " + str4 + " lastEditId: " + mVarE2.f335914f, null);
                            yi3.h.c(yi3.h.f437076a, "KEY_CLICK_UNDO_EMOJI", 0, 2, null);
                            int iOrdinal9 = mVarE2.f335911c.ordinal();
                            if (iOrdinal9 == 0) {
                                qq4.q qVar14 = q2Var.f327655p;
                                if (qVar14 != null) {
                                    new qq4.a((qq4.n) qVar14).b(k6Var4, -1, str4);
                                }
                            } else if (iOrdinal9 == 1) {
                                qq4.q qVar15 = q2Var.f327655p;
                                if (qVar15 != null) {
                                    new qq4.a((qq4.n) qVar15).b(k6Var4, -3, str4);
                                }
                            } else {
                                if (iOrdinal9 != 2) {
                                    throw new oh5.j();
                                }
                                qq4.q qVar16 = q2Var.f327655p;
                                if (qVar16 != null) {
                                    new qq4.a((qq4.n) qVar16).b(k6Var4, -4, str4);
                                }
                            }
                        } else {
                            continue;
                        }
                    } else if (iOrdinal8 == 1) {
                        qe0.m mVarE3 = q2Var.E().f335957i.e(str4);
                        if (mVarE3 != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealEmoji FORWARD >> " + mVarE3.f335911c + " editId: " + str4 + " lastEditId: " + mVarE3.f335914f, null);
                            yi3.h.c(yi3.h.f437076a, "KEY_CLICK_REDO_EMOJI", 0, 2, null);
                            qq4.q qVar17 = q2Var.f327655p;
                            if (qVar17 != null) {
                                new qq4.a((qq4.n) qVar17).b(k6Var4, -2, str4);
                            }
                        }
                    } else if (iOrdinal8 == 2 && (mVarE = q2Var.E().f335957i.e(str4)) != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealEmoji EDIT >> " + mVarE.f335911c + ' ' + str4, null);
                        qq4.q qVar18 = q2Var.f327655p;
                        if (qVar18 != null) {
                            new qq4.a((qq4.n) qVar18).a(k6Var3);
                        }
                        qq4.q qVar19 = q2Var.f327655p;
                        if (qVar19 != null) {
                            ((qq4.n) qVar19).v(q2Var.B);
                        }
                        qq4.q qVar20 = q2Var.f327655p;
                        if (qVar20 != null) {
                            ((qq4.n) qVar20).q(mVarE.f335912d);
                        }
                    }
                }
            } else {
                String str5 = kVar.f335897b;
                q2Var.getClass();
                int iOrdinal10 = d1Var.ordinal();
                k6 k6Var5 = k6.CROP_PHOTO;
                if (iOrdinal10 == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealCrop UNDO >> " + str5, null);
                    qq4.q qVar21 = q2Var.f327655p;
                    if (qVar21 != null) {
                        new qq4.a((qq4.n) qVar21).b(k6Var5, -1, null);
                    }
                    yi3.h.c(yi3.h.f437076a, "KEY_CLICK_UNDO_CROP", 0, 2, null);
                } else if (iOrdinal10 == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "dealCrop FORWARD >> " + str5, null);
                    qq4.q qVar22 = q2Var.f327655p;
                    if (qVar22 != null) {
                        new qq4.a((qq4.n) qVar22).b(k6Var5, -2, null);
                    }
                    yi3.h.c(yi3.h.f437076a, "KEY_CLICK_REDO_CROP", 0, 2, null);
                }
            }
        }
    }
}
