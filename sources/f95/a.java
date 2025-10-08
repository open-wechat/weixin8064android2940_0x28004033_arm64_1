package f95;

import java.io.ByteArrayInputStream;
import kotlin.jvm.internal.o;

/* loaded from: classes15.dex */
public final class a {
    public final boolean a(byte[] b16) {
        o.g(b16, "b");
        f fVar = new f(new ByteArrayInputStream(b16));
        fVar.e(8);
        fVar.e(8);
        fVar.e(8);
        fVar.e(8);
        fVar.e(8);
        long jC = fVar.c(8);
        String.valueOf(jC);
        int i16 = (int) jC;
        if (i16 == 66) {
            return false;
        }
        fVar.e(8);
        fVar.g("SPS: seq_parameter_set_id");
        if (i16 == 100 || i16 == 110 || i16 == 122 || i16 == 144) {
            if (fVar.d("SPS: chroma_format_idc") == 3) {
                fVar.e(1);
            }
            fVar.g("SPS: bit_depth_luma_minus8");
            fVar.g("SPS: bit_depth_chroma_minus8");
            fVar.e(1);
            if (fVar.b("SPS: seq_scaling_matrix_present_lag")) {
                for (int i17 = 0; i17 < 8; i17++) {
                    if (fVar.b("SPS: seqScalingListPresentFlag")) {
                        if (i17 < 6) {
                            fVar.f(16);
                        } else {
                            fVar.f(64);
                        }
                    }
                }
            }
        }
        fVar.g("SPS: log2_max_frame_num_minus4");
        int iD = fVar.d("SPS: pic_order_cnt_type");
        if (iD == 0) {
            fVar.g("SPS: log2_max_pic_order_cnt_lsb_minus4");
        } else if (iD == 1) {
            fVar.e(1);
            fVar.g("SPS: offset_for_non_ref_pic");
            fVar.g("SPS: offset_for_top_to_bottom_field");
            int iD2 = fVar.d("SPS: num_ref_frames_in_pic_order_cnt_cycle");
            for (int i18 = 0; i18 < iD2; i18++) {
                fVar.g("SPS: offsetForRefFrame [" + i18 + ']');
            }
        }
        fVar.d("SPS: num_ref_frames");
        fVar.e(1);
        fVar.g("SPS: pic_width_in_mbs_minus1");
        fVar.g("SPS: pic_height_in_map_units_minus1");
        if (!fVar.b("SPS: frame_mbs_only_flag")) {
            fVar.e(1);
        }
        fVar.e(1);
        if (fVar.b("SPS: frame_cropping_flag")) {
            fVar.g("SPS: frame_crop_left_offset");
            fVar.g("SPS: frame_crop_right_offset");
            fVar.g("SPS: frame_crop_top_offset");
            fVar.g("SPS: frame_crop_bottom_offset");
        }
        if (!fVar.b("SPS: vui_parameters_present_flag")) {
            return false;
        }
        if (fVar.b("VUI: aspect_ratio_info_present_flag")) {
            long jC2 = fVar.c(8);
            String.valueOf(jC2);
            if (((int) jC2) == 255) {
                fVar.e(16);
                fVar.e(16);
            }
        }
        if (fVar.b("VUI: overscan_info_present_flag")) {
            fVar.e(1);
        }
        if (fVar.b("VUI: video_signal_type_present_flag")) {
            fVar.e(3);
            fVar.e(1);
            if (fVar.b("VUI: colour_description_present_flag")) {
                fVar.e(8);
                fVar.e(8);
                fVar.e(8);
            }
        }
        if (fVar.b("VUI: chroma_loc_info_present_flag")) {
            fVar.g("VUI chroma_sample_loc_type_top_field");
            fVar.g("VUI chroma_sample_loc_type_bottom_field");
        }
        if (fVar.b("VUI: timing_info_present_flag")) {
            fVar.e(32);
            fVar.e(32);
            fVar.e(1);
        }
        boolean zB = fVar.b("VUI: nal_hrd_parameters_present_flag");
        if (zB) {
            b(fVar);
        }
        boolean zB2 = fVar.b("VUI: vcl_hrd_parameters_present_flag");
        if (zB2) {
            b(fVar);
        }
        if (zB || zB2) {
            fVar.e(1);
        }
        fVar.e(1);
        if (!fVar.b("VUI: bitstream_restriction_flag")) {
            return false;
        }
        fVar.b("VUI: motion_vectors_over_pic_boundaries_flag");
        fVar.g("VUI max_bytes_per_pic_denom");
        fVar.g("VUI max_bits_per_mb_denom");
        fVar.g("VUI log2_max_mv_length_horizontal");
        fVar.g("VUI log2_max_mv_length_vertical");
        int iD3 = fVar.d("VUI num_reorder_frames");
        fVar.d("VUI: max_dec_frame_buffering");
        return iD3 != 0;
    }

    public final void b(f fVar) {
        int iD = fVar.d("SPS: cpb_cnt_minus1");
        fVar.e(4);
        fVar.e(4);
        if (iD >= 0) {
            int i16 = 0;
            while (true) {
                fVar.g("HRD: bit_rate_value_minus1");
                fVar.g("HRD: cpb_size_value_minus1");
                fVar.e(1);
                if (i16 == iD) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        fVar.e(5);
        fVar.e(5);
        fVar.e(5);
        fVar.e(5);
    }
}
