package com.tencent.mm.ui.report;

import com.tencent.mm.autogen.mmdata.rpt.LeftSlideOptionStruct;
import com.tencent.mm.storage.p3;
import kotlin.jvm.internal.o;
import nt0.e2;

/* loaded from: classes7.dex */
public abstract class e0 {
    public static final void a(int i16, String talker, p3 p3Var) {
        long j16;
        o.g(talker, "talker");
        LeftSlideOptionStruct leftSlideOptionStruct = new LeftSlideOptionStruct();
        if (i16 == 1) {
            j16 = 12;
        } else if (i16 == 2) {
            j16 = 15;
        } else if (i16 == 3) {
            j16 = 16;
        } else if (i16 != 4) {
            return;
        } else {
            j16 = 17;
        }
        leftSlideOptionStruct.f55722d = j16;
        leftSlideOptionStruct.f55723e = leftSlideOptionStruct.b("SessionName", talker, true);
        leftSlideOptionStruct.f55725g = e2.b(talker);
        leftSlideOptionStruct.f55724f = p3Var != null ? p3Var.g1() : 0L;
        leftSlideOptionStruct.k();
        if (i16 == 1) {
            int iG1 = p3Var != null ? p3Var.g1() : 0;
            LeftSlideOptionStruct leftSlideOptionStruct2 = new LeftSlideOptionStruct();
            leftSlideOptionStruct2.f55722d = 1L;
            leftSlideOptionStruct2.f55723e = leftSlideOptionStruct2.b("SessionName", talker, true);
            leftSlideOptionStruct2.f55725g = e2.b(talker);
            leftSlideOptionStruct2.f55724f = iG1;
            leftSlideOptionStruct2.k();
        }
    }
}
